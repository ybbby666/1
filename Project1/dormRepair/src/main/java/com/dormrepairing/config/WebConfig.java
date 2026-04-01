package com.dormrepairing.config;

import com.dormrepairing.intercepter.TokenIntercepter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {
    //@Autowired
    //private DemoIntercepter demoIntercepter;
    @Autowired
    private TokenIntercepter tokenIntercepter;

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // 映射 /images/** 到本地 D:/images/
        registry.addResourceHandler("/images/**")
                .addResourceLocations("file:D:/images/");
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {

        registry.addInterceptor(tokenIntercepter).addPathPatterns("/**");
    }
}