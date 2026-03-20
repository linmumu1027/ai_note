package com.ainote.service.impl;

import com.ainote.dto.request.AddTextDto;
import com.ainote.entity.TextInfo;
import com.ainote.mapper.TextInfoMapper;
import com.ainote.service.ITextInfoService;
import com.ainote.tools.CallLLMUtil;
import com.ainote.tools.PromptBuilder;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Objects;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author LinYZ
 * @since 2026-03-19
 */
@Service
public class TextInfoServiceImpl extends ServiceImpl<TextInfoMapper, TextInfo> implements ITextInfoService {

    @Resource
    private CallLLMUtil callLLMUtil;


    @Transactional
    @Override
    public void addTest(AddTextDto dto) {
        if (Objects.equals(0, Integer.valueOf(dto.getType()))) {
            // 原文存入
            TextInfo textInfo = new TextInfo();
            textInfo.setType(dto.getType());
            textInfo.setTextOrigin(dto.getTextOrigin());
            save(textInfo);

        }
        String content = PromptBuilder.build(dto.getType(), dto.getTextOrigin());
        //调用大模型
        callLLMUtil.callDS(content);

    }

}
