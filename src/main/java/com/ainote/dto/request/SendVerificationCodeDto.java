package com.ainote.dto.request;

import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

/**
 * 发送验证码接口的请求体
 * <p>
 * 对应接口：POST /userInfo/sendVerificationCode
 * 用于注册前验证手机号或验证码登录场景。
 * </p>
 */
@Getter
@Setter
public class SendVerificationCodeDto implements Serializable {

    /**
     * 接收验证码的手机号，必填
     */
    private String phoneNumber;
}
