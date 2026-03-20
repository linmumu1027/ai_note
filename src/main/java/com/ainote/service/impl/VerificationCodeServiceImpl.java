package com.ainote.service.impl;

import com.ainote.service.IVerificationCodeService;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 验证码服务实现类
 * <p>
 * 负责验证码的生成、存储、校验及过期管理。当前使用内存（ConcurrentHashMap）存储，
 * 适用于单机开发/测试环境。生产环境建议切换为 Redis 等分布式存储，以支持多实例部署
 * 及服务重启后数据不丢失。
 * </p>
 * <p>
 * 数据流转说明：
 * <ol>
 *   <li>sendCode：生成验证码存入 codeStore，key=手机号，value=验证码+过期时间</li>
 *   <li>verifyCode：从 codeStore 校验，成功则移除，防止重复使用</li>
 *   <li>verifyAndMarkPhone：先 verifyCode，通过后写入 verifiedPhones 标记该手机号已验证</li>
 *   <li>consumePhoneVerified：注册时从 verifiedPhones 校验并移除，确保验证结果一次性使用</li>
 * </ol>
 * </p>
 *
 * @author LinYZ
 * @since 2026-03-19
 */
@Service
public class VerificationCodeServiceImpl implements IVerificationCodeService {

    /** 验证码位数 */
    private static final int CODE_LENGTH = 6;
    /** 验证码有效时长（分钟），超时后需重新获取 */
    private static final int EXPIRE_MINUTES = 5;
    /** 手机号"已通过验证"状态的有效时长（分钟），此时间内可调用注册接口 */
    private static final int VERIFIED_EXPIRE_MINUTES = 10;
    private static final Random RANDOM = new Random();

    /**
     * 验证码存储：手机号 -> (验证码, 过期时间戳)
     * 使用 ConcurrentHashMap 保证多线程安全
     */
    private final Map<String, CodeWithExpiry> codeStore = new ConcurrentHashMap<>();

    /**
     * 已通过验证的手机号缓存：手机号 -> 过期时间戳
     * 注册时需先在此表中存在且未过期，校验通过后会被移除（消费）
     */
    private final Map<String, Long> verifiedPhones = new ConcurrentHashMap<>();

    /**
     * 发送验证码到指定手机号
     * <p>
     * 生成6位随机数字验证码，存入 codeStore 并设置过期时间。
     * 当前为模拟实现：未接入真实短信通道，开发环境下将验证码打印至控制台便于联调。
     * </p>
     */
    @Override
    public String sendCode(String phoneNumber) {
        if (phoneNumber == null || phoneNumber.isBlank()) {
            throw new IllegalArgumentException("手机号不能为空");
        }
        String code = generateCode();
        long expireTime = System.currentTimeMillis() + EXPIRE_MINUTES * 60 * 1000L;
        codeStore.put(phoneNumber.trim(), new CodeWithExpiry(code, expireTime));
        // TODO: 生产环境需接入真实短信服务（阿里云、腾讯云等）
        // 开发环境打印到控制台，便于调试
        System.out.println("[开发环境] 手机号 " + phoneNumber + " 验证码: " + code + "，有效期" + EXPIRE_MINUTES + "分钟");
        return code;
    }

    /**
     * 校验验证码是否正确且未过期
     * <p>
     * 校验成功后立即从 codeStore 中移除，确保同一验证码只能使用一次。
     * </p>
     */
    @Override
    public boolean verifyCode(String phoneNumber, String code) {
        if (phoneNumber == null || phoneNumber.isBlank() || code == null || code.isBlank()) {
            return false;
        }
        CodeWithExpiry stored = codeStore.get(phoneNumber.trim());
        if (stored == null) {
            return false;
        }
        if (System.currentTimeMillis() > stored.expireTime) {
            codeStore.remove(phoneNumber.trim());
            return false;
        }
        boolean matches = code.trim().equals(stored.code);
        if (matches) {
            codeStore.remove(phoneNumber.trim()); // 验证成功后移除，防止重复使用
        }
        return matches;
    }

    /**
     * 验证手机号并标记为已通过验证
     * <p>
     * 先调用 verifyCode 校验，通过后将手机号写入 verifiedPhones，供后续注册接口使用。
     * </p>
     */
    @Override
    public boolean verifyAndMarkPhone(String phoneNumber, String code) {
        if (!verifyCode(phoneNumber, code)) {
            return false;
        }
        long expireTime = System.currentTimeMillis() + VERIFIED_EXPIRE_MINUTES * 60 * 1000L;
        verifiedPhones.put(phoneNumber.trim(), expireTime);
        return true;
    }

    /**
     * 校验并消费手机号的已验证状态
     * <p>
     * 注册接口调用。若手机号在 verifiedPhones 中存在且未过期，则移除并返回 true；
     * 否则返回 false。消费后该状态不可再次使用，防止重复注册。
     * </p>
     */
    @Override
    public boolean consumePhoneVerified(String phoneNumber) {
        if (phoneNumber == null || phoneNumber.isBlank()) {
            return false;
        }
        Long expireTime = verifiedPhones.get(phoneNumber.trim());
        if (expireTime == null) {
            return false;
        }
        if (System.currentTimeMillis() > expireTime) {
            verifiedPhones.remove(phoneNumber.trim());
            return false;
        }
        verifiedPhones.remove(phoneNumber.trim());
        return true;
    }

    /**
     * 生成指定位数的随机数字验证码
     */
    private String generateCode() {
        StringBuilder sb = new StringBuilder(CODE_LENGTH);
        for (int i = 0; i < CODE_LENGTH; i++) {
            sb.append(RANDOM.nextInt(10));
        }
        return sb.toString();
    }

    /** 验证码及其过期时间戳的封装 */
    private record CodeWithExpiry(String code, long expireTime) {}
}
