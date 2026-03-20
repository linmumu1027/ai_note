package com.ainote.tools;

import jakarta.annotation.Resource;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class CallLLMUtil {

    @Resource
    private RestTemplate restTemplate;

    public String callDS(String content) {

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth("sk-4df7fe24d1234766abcd7807e92d11ba");

        String body = """
                {
                  "model": "deepseek-chat",
                  "messages": [
                    {"role": "user", "content": "%s"}
                  ]
                }
                """.formatted(content);

        HttpEntity<String> request = new HttpEntity<>(body, headers);

        return restTemplate.postForObject(
                "https://api.deepseek.com/chat/completions\n",
                request,
                String.class
        );
    }
}
