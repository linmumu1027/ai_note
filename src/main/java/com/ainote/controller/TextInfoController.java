package com.ainote.controller;

import com.ainote.dto.request.AddTextDto;
import com.ainote.service.ITextInfoService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * <p>
 * 前端控制器
 * </p>
 *
 * @author LinYZ
 * @since 2026-03-19
 */
@RestController
@RequestMapping("/textInfo")
public class TextInfoController {

    @Resource
    private ITextInfoService textInfoService;

    @PostMapping(value = "addTest")
    public void addTest(@RequestBody AddTextDto dto) {
        textInfoService.addTest(dto);
    }

}
