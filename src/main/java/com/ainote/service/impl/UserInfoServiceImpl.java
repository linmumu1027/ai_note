package com.ainote.service.impl;

import com.ainote.dto.request.UserRegisterOrLoginDto;
import com.ainote.entity.UserInfo;
import com.ainote.mapper.UserInfoMapper;
import com.ainote.service.IUserInfoService;
import com.ainote.service.IVerificationCodeService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.Objects;

/**
 * 用户信息服务实现类
 * <p>
 * 负责用户注册、登录等核心业务逻辑。注册与登录共用一个入口方法 registerOrLogin，
 * 通过 operationType 区分：0=注册，1=登录。
 * </p>
 * <p>
 * 注册流程（需按顺序完成）：
 * 1. 用户输入手机号，调用 sendVerificationCode 发送验证码
 * 2. 用户输入验证码，调用 verifyPhone 完成手机号验证
 * 3. 用户填写账号、密码、用户名等，调用 registerOrLogin(operationType=0) 完成注册
 * </p>
 * <p>
 * 登录方式：
 * - 账号密码登录：传入 account、password
 * - 验证码登录：传入 phoneNumber、verificationCode（需先调用 sendVerificationCode）
 * </p>
 *
 * @author LinYZ
 * @since 2026-03-19
 */
@Service
public class UserInfoServiceImpl extends ServiceImpl<UserInfoMapper, UserInfo> implements IUserInfoService {

    @Resource
    private IVerificationCodeService verificationCodeService;

    /**
     * 注册或登录的统一入口
     * <p>
     * 根据 operationType 分发到注册或登录逻辑。注册时需先完成手机号验证（verifyPhone），
     * 否则会抛出异常提示用户先验证。
     * </p>
     *
     * @param dto 包含操作类型及账号、密码、手机号等字段的请求体
     * @return true-操作成功
     * @throws IllegalArgumentException 参数为空、操作类型无效、校验失败时抛出
     */
    @Transactional
    @Override
    public boolean registerOrLogin(UserRegisterOrLoginDto dto) {
        if (dto == null) {
            throw new IllegalArgumentException("参数不能为空");
        }

        // operationType=0：注册
        if (Objects.equals((byte) 0, dto.getOperationType())) {
            registerCheck(dto);
            UserInfo userInfo = new UserInfo();
            userInfo.setAccount(dto.getAccount());
            userInfo.setPassword(dto.getPassword());
            userInfo.setPhoneNumber(dto.getPhoneNumber());
            userInfo.setName(dto.getName());
            userInfo.setIdCard(dto.getIdCard());
            userInfo.setIsVip((byte) 0);
            userInfo.setUserStatus((byte) 1); // 1=正常使用
            return save(userInfo);
        }

        // operationType=1：登录
        if (Objects.equals((byte) 1, dto.getOperationType())) {
            return login(dto);
        }

        throw new IllegalArgumentException("无效的操作类型");
    }

    /**
     * 登录逻辑，支持两种方式
     * <p>
     * 1. 验证码登录：传入 phoneNumber + verificationCode，先校验验证码，再根据手机号查用户
     * 2. 密码登录：传入 account + password，根据账号查用户并校验密码
     * 任一方式均会校验用户状态（userStatus=1 正常），异常状态不允许登录。
     * </p>
     */
    private boolean login(UserRegisterOrLoginDto dto) {
        // 方式一：验证码登录（手机号+验证码）
        if (StringUtils.hasText(dto.getVerificationCode()) && StringUtils.hasText(dto.getPhoneNumber())) {
            if (!verificationCodeService.verifyCode(dto.getPhoneNumber(), dto.getVerificationCode())) {
                throw new IllegalArgumentException("验证码错误或已过期");
            }
            UserInfo user = lambdaQuery()
                    .eq(UserInfo::getPhoneNumber, dto.getPhoneNumber())
                    .one();
            if (user == null) {
                throw new IllegalArgumentException("该手机号未注册");
            }
            if (!Objects.equals((byte) 1, user.getUserStatus())) {
                throw new IllegalArgumentException("账号状态异常，无法登录");
            }
            return true;
        }

        // 方式二：账号密码登录
        if (StringUtils.hasText(dto.getAccount()) && StringUtils.hasText(dto.getPassword())) {
            UserInfo user = lambdaQuery()
                    .eq(UserInfo::getAccount, dto.getAccount())
                    .one();
            if (user == null) {
                throw new IllegalArgumentException("账号不存在");
            }
            if (!Objects.equals(dto.getPassword(), user.getPassword())) {
                throw new IllegalArgumentException("密码错误");
            }
            if (!Objects.equals((byte) 1, user.getUserStatus())) {
                throw new IllegalArgumentException("账号状态异常，无法登录");
            }
            return true;
        }

        throw new IllegalArgumentException("请提供账号密码，或手机号+验证码进行登录");
    }

    /**
     * 注册前校验
     * <p>
     * 校验项包括：必填项（账号、密码、手机号、用户名）、手机号是否已完成验证、
     * 账号唯一性、手机号唯一性。校验不通过时抛出 IllegalArgumentException。
     * </p>
     * <p>
     * 手机号验证状态通过 consumePhoneVerified 获取，即用户需先调用 verifyPhone 接口
     * 完成验证，验证通过后10分钟内可调用本注册接口。
     * </p>
     */
    private void registerCheck(UserRegisterOrLoginDto dto) {
        if (!StringUtils.hasText(dto.getAccount())) {
            throw new IllegalArgumentException("账号不能为空");
        }
        if (!StringUtils.hasText(dto.getPassword())) {
            throw new IllegalArgumentException("密码不能为空");
        }
        if (!StringUtils.hasText(dto.getPhoneNumber())) {
            throw new IllegalArgumentException("手机号不能为空");
        }
        if (!StringUtils.hasText(dto.getName())) {
            throw new IllegalArgumentException("用户名不能为空");
        }
        if (!verificationCodeService.consumePhoneVerified(dto.getPhoneNumber())) {
            throw new IllegalArgumentException("请先完成手机号验证，或验证已过期请重新验证");
        }

        boolean accountExists = lambdaQuery()
                .eq(UserInfo::getAccount, dto.getAccount())
                .exists();
        if (accountExists) {
            throw new IllegalArgumentException("账号已存在");
        }

        boolean phoneExists = lambdaQuery()
                .eq(UserInfo::getPhoneNumber, dto.getPhoneNumber())
                .exists();
        if (phoneExists) {
            throw new IllegalArgumentException("手机号已被注册");
        }
    }
}

