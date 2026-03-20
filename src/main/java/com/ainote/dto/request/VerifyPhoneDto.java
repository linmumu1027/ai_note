package com.ainote.dto.request;

import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

/**
 * 验证手机号接口的请求体
 * <p>
 * 对应接口：POST /userInfo/verifyPhone
 * 注册流程第二步：用户输入收到的验证码后调用，校验通过后该手机号在有效期内可进行注册。
 * </p>
 */
@Getter
@Setter
public class VerifyPhoneDto implements Serializable {

    /**
     * 待验证的手机号，必填
     */
    private String phoneNumber;

    /**
     * 用户输入的验证码，必填（由 sendVerificationCode 接口下发）
     */
    private String verificationCode;
}
