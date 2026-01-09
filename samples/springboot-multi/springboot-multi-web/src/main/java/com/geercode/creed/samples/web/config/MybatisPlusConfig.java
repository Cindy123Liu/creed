/*
 * Copyright 2018-2050 the original author or authors.
 * Powered by Yimei Corp.
 * All Rights Reserved.
 */

package com.geercode.creed.samples.web.config;

import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler;
import com.baomidou.mybatisplus.extension.plugins.MybatisPlusInterceptor;
import com.baomidou.mybatisplus.extension.plugins.inner.PaginationInnerInterceptor;
import org.apache.ibatis.reflection.MetaObject;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Date;

/**
 * <p>Description : MybatisPlusConfig</p>
 * <p>Created on  : 2018-09-10 18:56</p>
 *
 * @author jerryniu
 * @since 1.0.0
 */
@Configuration
@MapperScan("com.geercode.creed.samples.repo.dao")
public class MybatisPlusConfig {
    @Bean
    public MybatisPlusInterceptor mybatisPlusInterceptor() {
        MybatisPlusInterceptor interceptor = new MybatisPlusInterceptor();
        interceptor.addInnerInterceptor(new PaginationInnerInterceptor());
        return interceptor;
    }

    @Bean
    public MetaObjectHandler metaObjectHandler() {
        return new MetaObjectHandlerSub();
    }

    private static class MetaObjectHandlerSub implements MetaObjectHandler {
        private static final String SYSTEM_ID = "SYSTEM";

        @Override
        public void insertFill(MetaObject metaObject) {
            Date nower = new Date();
            setFieldValByName("creatorId", SYSTEM_ID, metaObject);
            setFieldValByName("createTime", nower, metaObject);
            setFieldValByName("updaterId", SYSTEM_ID, metaObject);
            setFieldValByName("updateTime", nower, metaObject);
        }

        @Override
        public void updateFill(MetaObject metaObject) {
            Date nower = new Date();
            setFieldValByName("updaterId", SYSTEM_ID, metaObject);
            setFieldValByName("updateTime", nower, metaObject);
        }
    }
}
