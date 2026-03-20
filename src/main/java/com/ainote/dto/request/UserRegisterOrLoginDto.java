package com.ainote.dto.request;

import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

/**
 * 用户注册/登录请求体
 * <p>
 * 同一 DTO 同时承载注册与登录请求，通过 operationType 区分。
 * 注册(0)：必填 account、password、phoneNumber、name；phoneNumber 需先通过 verifyPhone 验证。
 * 登录(1)：两种方式二选一——①account+password ②phoneNumber+verificationCode。
 * </p>
 */
@Getter
@Setter
public class UserRegisterOrLoginDto implements Serializable {

    /**
     * 操作类型：0-注册，1-登录
     */
    private Byte operationType;

    /**
     * 用户名/昵称，注册时必填
     */
    private String name;

    /**
     * 登录账号，注册时必填；密码登录时与 password 一起传入
     */
    private String account;

    /**
     * 登录密码，注册时必填；密码登录时与 account 一起传入
     */
    private String password;

    /**
     * 手机号，注册时必填；验证码登录时与 verificationCode 一起传入
     */
    private String phoneNumber;

    /**
     * 身份证号，注册时选填
     */
    private String idCard;

    /**
     * 手机验证码，仅验证码登录时必填（需先调用 sendVerificationCode 获取）
     */
    private String verificationCode;

}
