package com.ainote.generator;

import com.baomidou.mybatisplus.generator.FastAutoGenerator;
import com.baomidou.mybatisplus.generator.config.OutputFile;
import com.baomidou.mybatisplus.generator.engine.VelocityTemplateEngine;

import java.nio.file.Paths;
import java.util.Collections;

/**
 * MyBatis Plus 代码生成器
 * 运行此类的 main 方法即可生成代码
 */
public class MyGenerator {

    public static void main(String[] args) {
        FastAutoGenerator.create("jdbc:mysql://localhost:3306/ainote?useUnicode=true&characterEncoding=utf-8&allowMultiQueries=true&useSSL=false&allowPublicKeyRetrieval=true", "root", "961027")
                .globalConfig(builder -> builder
                        .author("LinYZ")
                        .outputDir(Paths.get(System.getProperty("user.dir")) + "/src/main/java")
                        .commentDate("yyyy-MM-dd")
                )
                .packageConfig(builder -> builder
                        .parent("com.ainote")
                        .entity("entity")
                        .mapper("mapper")
                        .service("service")
                        .serviceImpl("service.impl")
                        // XML文件输出到 resources/mapper 目录
                        .pathInfo(Collections.singletonMap(
                                OutputFile.xml,
                                System.getProperty("user.dir") + "/src/main/resources/mapper"
                        )))
                .strategyConfig(builder -> builder
                        .entityBuilder()
                        .enableLombok()
                        .logicDeleteColumnName("is_deleted")
                        .enableFileOverride()   // 覆盖实体类文件
                )
                .templateEngine(new VelocityTemplateEngine())
                .execute();
        System.out.println("🎉 代码生成完成！");
        System.out.println("生成位置：src/main/java/com/ainote/");
        System.out.println("XML位置：src/main/resources/mapper/");
    }
}