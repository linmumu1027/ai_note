package com.ainote.service;

import com.ainote.dto.request.AddTextDto;
import com.ainote.entity.TextInfo;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author LinYZ
 * @since 2026-03-19
 */
public interface ITextInfoService extends IService<TextInfo> {

    void addTest(AddTextDto dto);
}
