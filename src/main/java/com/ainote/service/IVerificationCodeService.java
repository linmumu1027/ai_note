package com.ainote.service;

/**
 * 验证码服务接口
 * <p>
 * 本接口封装了手机验证码相关的核心能力，主要服务于以下业务场景：
 * <ul>
 *   <li>用户注册：注册前需先通过验证码校验手机号归属，确保手机号真实有效</li>
 *   <li>验证码登录：用户可使用手机号+验证码方式免密登录</li>
 * </ul>
 * 实现类需保证验证码的存储、校验及过期管理符合安全规范。
 * </p>
 *
 * @author LinYZ
 * @since 2026-03-19
 */
public interface IVerificationCodeService {

    /**
     * 向指定手机号发送短信验证码
     * <p>
     * 生成6位随机数字验证码并存储，有效期5分钟。
     * 生产环境需接入真实短信通道（如阿里云、腾讯云），此处接口仅定义行为契约。
     * </p>
     *
     * @param phoneNumber 接收验证码的手机号，不能为空
     * @return 本次发送的验证码（开发/联调时可返回便于测试，生产环境建议不返回）
     * @throws IllegalArgumentException 当手机号为空时抛出
     */
    String sendCode(String phoneNumber);

    /**
     * 校验用户输入的验证码是否与下发的一致
     * <p>
     * 校验成功后会立即删除存储的验证码，防止同一验证码被重复使用。
     * 若验证码已过期或不存在，返回 false。
     * </p>
     *
     * @param phoneNumber 手机号
     * @param code        用户输入的验证码
     * @return true-校验通过，false-验证码错误、过期或不存在
     */
    boolean verifyCode(String phoneNumber, String code);

    /**
     * 验证手机号并标记为"已通过验证"
     * <p>
     * 用于注册流程的第二步：用户收到验证码并输入后，调用此方法完成验证。
     * 验证通过后，该手机号会被标记为已验证状态（有效期约10分钟），
     * 在此期间内用户可调用注册接口完成账号创建。此设计将"验证手机号"与"提交注册"拆分为两个步骤，
     * 避免在注册接口中重复传递验证码，同时便于前端分步展示表单。
     * </p>
     *
     * @param phoneNumber 手机号
     * @param code        用户输入的验证码
     * @return true-验证通过且已标记，false-验证码错误或已过期
     */
    boolean verifyAndMarkPhone(String phoneNumber, String code);

    /**
     * 校验并消费手机号的"已通过验证"状态
     * <p>
     * 注册接口内部调用。当用户提交注册请求时，需确认其手机号已在此前的 verifyPhone 步骤中验证通过。
     * 本方法会检查该手机号是否处于已验证且未过期状态，若通过则移除该状态（消费），
     * 确保同一验证结果不能被多次用于注册。
     * </p>
     *
     * @param phoneNumber 待校验的手机号
     * @return true-该手机号已通过验证且未过期，可继续注册；false-未验证或已过期
     */
    boolean consumePhoneVerified(String phoneNumber);
}
