package com.ainote;


import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.ainote.mapper")
public class AiNoteApplication {

    public static void main(String[] args) {
        SpringApplication.run(AiNoteApplication.class, args);
    }

}
