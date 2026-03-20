package com.ainote.controller;

import com.ainote.dto.request.SendVerificationCodeDto;
import com.ainote.dto.request.UserRegisterOrLoginDto;
import com.ainote.dto.request.VerifyPhoneDto;
import com.ainote.service.IUserInfoService;
import com.ainote.service.IVerificationCodeService;
import jakarta.annotation.Resource;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

/**
 * 用户信息相关接口控制器
 * <p>
 * 提供用户注册、登录、验证码发送与手机号验证等 HTTP 接口。
 * 接口路径前缀：/userInfo
 * </p>
 * <p>
 * 典型调用顺序（注册）：
 * 1. POST /userInfo/sendVerificationCode - 发送验证码
 * 2. POST /userInfo/verifyPhone - 验证手机号
 * 3. POST /userInfo/registerOrLogin - 提交注册（operationType=0）
 * </p>
 *
 * @author LinYZ
 * @since 2026-03-19
 */
@RestController
@RequestMapping("/userInfo")
public class UserInfoController {

    @Resource
    private IUserInfoService userInfoService;

    @Resource
    private IVerificationCodeService verificationCodeService;

    /**
     * 注册或登录
     * <p>
     * 根据请求体中的 operationType 执行注册（0）或登录（1）。
     * 注册时需先完成 verifyPhone，否则会提示"请先完成手机号验证"。
     * </p>
     *
     * @param dto 见 UserRegisterOrLoginDto，需包含 operationType 及对应字段
     * @return true-成功
     */
    @PostMapping(value = "registerOrLogin")
    public Boolean registerOrLogin(@RequestBody UserRegisterOrLoginDto dto) {
        return userInfoService.registerOrLogin(dto);
    }

    /**
     * 发送手机验证码
     * <p>
     * 向指定手机号发送6位数字验证码，有效期5分钟。
     * 使用场景：注册前验证手机号、验证码登录。
     * 当前为模拟实现，开发环境下验证码会打印至服务端控制台。
     * </p>
     *
     * @param dto 至少包含 phoneNumber
     * @return true-发送成功
     */
    @PostMapping(value = "sendVerificationCode")
    public Boolean sendVerificationCode(@RequestBody SendVerificationCodeDto dto) {
        if (dto == null || !StringUtils.hasText(dto.getPhoneNumber())) {
            throw new IllegalArgumentException("手机号不能为空");
        }
        verificationCodeService.sendCode(dto.getPhoneNumber());
        return true;
    }

    /**
     * 验证手机号（注册流程第二步）
     * <p>
     * 用户输入收到的验证码后调用本接口。校验通过后，系统会标记该手机号"已通过验证"，
     * 有效期约10分钟。在此有效期内，用户可调用 registerOrLogin 完成注册；
     * 超时需重新执行 sendVerificationCode -> verifyPhone 流程。
     * </p>
     *
     * @param dto 需包含 phoneNumber、verificationCode
     * @return true-验证通过
     */
    @PostMapping(value = "verifyPhone")
    public Boolean verifyPhone(@RequestBody VerifyPhoneDto dto) {
        if (dto == null || !StringUtils.hasText(dto.getPhoneNumber())) {
            throw new IllegalArgumentException("手机号不能为空");
        }
        if (!StringUtils.hasText(dto.getVerificationCode())) {
            throw new IllegalArgumentException("验证码不能为空");
        }
        if (!verificationCodeService.verifyAndMarkPhone(dto.getPhoneNumber(), dto.getVerificationCode())) {
            throw new IllegalArgumentException("验证码错误或已过期");
        }
        return true;
    }

    /** 测试接口，用于连通性校验 */
    @GetMapping(value = "test")
    public String test() {
        return "你好呀小吉！";
    }

}
