package com.ainote.test;

import com.ainote.entity.UserInfo;
import com.ainote.mapper.UserInfoMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class MyBatisTest {
    
    @Autowired
    private UserInfoMapper userInfoMapper;
    
    @Test
    void testMapper() {
        System.out.println("=== 开始测试 Mapper ===");
        System.out.println("Mapper 实例: " + userInfoMapper);
        System.out.println("Mapper 类: " + userInfoMapper.getClass().getName());
        
        try {
            // 测试 insert
            UserInfo user = new UserInfo();
            user.setName("测试用户");
            user.setAccount("test@example.com");
            user.setPassword("123456");
            
            int result = userInfoMapper.insert(user);
            System.out.println("Insert 结果: " + result);
            System.out.println("生成的 ID: " + user.getId());
        } catch (Exception e) {
            System.out.println("错误信息: " + e.getMessage());
            e.printStackTrace();
        }
    }
}