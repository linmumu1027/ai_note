package com.ainote.test;

import com.ainote.tools.CallLLMUtil;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class CallLLMTest {

    @Resource
    private CallLLMUtil callLLMUtil;

    @Test
    void testDSLLM() {
        String content = "你好呀，deepseek，我叫木木，可以给我介绍一下你自己吗";
        String resp = callLLMUtil.callDS(content);
        System.out.printf(resp);

    }
}
