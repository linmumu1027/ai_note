package com.ainote.service;

import com.ainote.dto.request.UserRegisterOrLoginDto;
import com.ainote.entity.UserInfo;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * 用户信息服务接口
 * <p>
 * 定义用户注册、登录等业务方法。注册需先完成手机号验证（verifyPhone），
 * 登录支持账号密码与验证码两种方式。
 * </p>
 *
 * @author LinYZ
 * @since 2026-03-19
 */
public interface IUserInfoService extends IService<UserInfo> {

    /**
     * 注册或登录
     *
     * @param dto 包含 operationType（0=注册，1=登录）及相应字段
     * @return true-成功
     */
    boolean registerOrLogin(UserRegisterOrLoginDto dto);
}
