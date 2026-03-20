package com.ainote.config;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import java.util.List;

/**
 * SpringDoc OpenAPI 配置
 * 访问地址：http://localhost:8080/swagger-ui/index.html
 */
@Configuration
@Profile({"dev", "test"})  // 只在开发和测试环境启用
public class SwaggerConfig {

    /**
     * 配置 OpenAPI 基础信息
     */
    @Bean
    public OpenAPI myOpenAPI() {
        return new OpenAPI()
                // API 信息
                .info(new Info()
                        .title("AI Note API 文档")
                        .description("这是一个 AI 笔记项目的 REST API 文档")
                        .version("v1.0.0")
                        .contact(new Contact()
                                .name("LinYZ")
                                .email("linmumu1027@gmail.com")
                                .url("https://github.com/linmumu"))
                        .license(new License()
                                .name("Apache 2.0")
                                .url("http://www.apache.org/licenses/LICENSE-2.0.html"))
                        .termsOfService("https://example.com/terms"))

                // 服务器地址
                .servers(List.of(
                        new Server()
                                .url("http://localhost:8080")
                                .description("本地开发环境"),
                        new Server()
                                .url("https://dev.ainote.com")
                                .description("测试环境"),
                        new Server()
                                .url("https://api.ainote.com")
                                .description("生产环境")
                ))

                // 外部文档
                .externalDocs(new ExternalDocumentation()
                        .description("AI Note 项目 Wiki")
                        .url("https://github.com/yourname/ai-note/wiki"));
    }

    /**
     * 用户管理 API 分组
     */
    @Bean
    public GroupedOpenApi userApi() {
        return GroupedOpenApi.builder()
                .group("用户管理")
                .pathsToMatch("/userInfo/**")
                .addOpenApiCustomizer(openApi -> openApi.info(new Info().title("用户管理 API")))
                .build();
    }

    /**
     * 笔记管理 API 分组
     */
    @Bean
    public GroupedOpenApi noteApi() {
        return GroupedOpenApi.builder()
                .group("笔记管理")
                .pathsToMatch("/textInfo/**")
                .addOpenApiCustomizer(openApi -> openApi.info(new Info().title("笔记管理 API")))
                .build();
    }

    /**
     * 公共 API 分组
     */
    @Bean
    public GroupedOpenApi publicApi() {
        return GroupedOpenApi.builder()
                .group("公共接口")
                .pathsToMatch("/public/**")
                .addOpenApiCustomizer(openApi -> openApi.info(new Info().title("公共 API")))
                .build();
    }

    /**
     * 系统管理 API 分组
     */
    @Bean
    public GroupedOpenApi systemApi() {
        return GroupedOpenApi.builder()
                .group("系统管理")
                .pathsToMatch("/system/**", "/manage/**", "/actuator/**")
                .addOpenApiCustomizer(openApi -> openApi.info(new Info().title("系统管理 API")))
                .build();
    }
}