package com.ainote.dto.request;

import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

/**
 * 文本添加类
 */
@Getter
@Setter
public class AddTextDto implements Serializable {

    /**
     * 总结类型 0原文 1简单总结 2高级总结 3观点提炼 4关键字提炼
     */
    private Byte type;

    /**
     * 发送原文
     */
    private String textOrigin;

}
