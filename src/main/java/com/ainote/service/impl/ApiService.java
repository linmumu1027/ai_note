package com.ainote.service.impl;

import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class ApiService {

    @Resource
    private RestTemplate restTemplate;

    public String callApi() {
        String url = "http://localhost:8080/userInfo/test";

        String result = restTemplate.getForObject(url, String.class);

        return result;
    }
}