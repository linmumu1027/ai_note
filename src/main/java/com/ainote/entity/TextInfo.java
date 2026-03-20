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
@TableName("text_info")
public class TextInfo implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 自增id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 用户id
     */
    private Long userId;

    /**
     * 总结类型 0原文 1简单总结 2高级总结 3观点提炼 4关键字提炼
     */
    private Byte type;

    /**
     * 发送原文
     */
    private String textOrigin;

    /**
     * 提示词
     */
    private String prompt;

    /**
     * 是否发送成功 0未成功 1成功
     */
    private Byte sendStatus;

    /**
     * 返回文本
     */
    private String textReturn;

    /**
     * 0未删除 1已删除
     */
    @TableLogic
    private Byte isDeleted;
}
