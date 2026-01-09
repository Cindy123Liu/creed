/*
 * Copyright 2018-2050 the original author or authors.
 * Powered by Yimei Corp.
 * All Rights Reserved.
 */

package com.geercode.creed.samples.web.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.geercode.creed.samples.web.common.SystemConstant;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.web.servlet.error.AbstractErrorController;
import org.springframework.boot.autoconfigure.web.servlet.error.ErrorViewResolver;
import org.springframework.boot.web.error.ErrorAttributeOptions;
import org.springframework.boot.web.servlet.error.ErrorAttributes;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;
import java.util.List;
import java.util.Map;

/**
 * <p>Description : 全局错误处理</p>
 * <p>Created on  : 2018-09-20 18:39</p>
 *
 * @author jerryniu
 * @since 1.0.0
 */
@RestController
@RequestMapping("${server.error.path:${error.path:/error}}")
public class GlobalErrController extends AbstractErrorController {
    @Value("${spring.profiles.active}")
    private String activeProfile;

    /**
     * <p>description : 构造器中加载springboot环境中的相关配置</p>
     * <p>create   on : 2018-09-20 19:11:54</p>
     *
     * @author jerryniu
     * @version 1.0.0
     */
    public GlobalErrController(ErrorAttributes errorAttributes,
            @Autowired(required = false) List<ErrorViewResolver> errorViewResolvers) {
        super(errorAttributes, errorViewResolvers);
    }

    /**
     * <p>description : 统一错误返回json,只在开发环境生效,其他环境返回空字符串</p>
     * <p>create   on : 2018-09-20 19:03:40</p>
     *
     * @author jerryniu
     * @version 1.0.0
     */
    @RequestMapping(produces = {MediaType.APPLICATION_JSON_VALUE})
    @ResponseBody
    public String error(HttpServletRequest request) {
        if (SystemConstant.PROFILE_DEV.equals(activeProfile)) {
            Map<String, Object> body = getErrorAttributes(request, ErrorAttributeOptions.defaults());
            HttpStatus status = getStatus(request);
            try {
                return new ObjectMapper().writerWithDefaultPrettyPrinter()
                        .writeValueAsString(new ResponseEntity<Map<String, Object>>(body, status));
            } catch (Throwable ex) {
                ex.printStackTrace();
                return "{\"error\" : \"jackson error\"}";
            }
        }
        return "";
    }
}
