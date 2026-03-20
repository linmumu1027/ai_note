package com.ainote.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import lombok.Getter;
import lombok.Setter;

/**
 * <p>
 * 
 * </p>
 *
 * @author LinYZ
 * @since 2026-03-19
 */
@Getter
@Setter
@TableName("user_info")
public class UserInfo implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 用户名
     */
    private String name;

    /**
     * 登录账号
     */
    private String account;

    /**
     * 登录密码
     */
    private String password;

    /**
     * 绑定电话
     */
    private String phoneNumber;

    /**
     * 身份证号
     */
    private String idCard;

    /**
     * 验证码
     */
    private String verificationCode;

    /**
     * 0非 1是
     */
    private Byte isVip;

    /**
     * 0已注销 1正常使用 2已封禁 3审查中
     */
    private Byte userStatus;

    /**
     * 备注
     */
    private String remark;

    /**
     * 0未删除 1已删除
     */
    @TableLogic
    private Byte isDeleted;
}
