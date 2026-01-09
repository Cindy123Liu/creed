/*
 * Copyright 2018-2050 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.geercode.creed.samples.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * <p>Description : 测试swagger</p>
 * <p>Created on  : 2018-08-27 21:55</p>
 *
 * @author jerryniu
 * @version 1.0.0
 */
@Tag(name = "测试接口")
@Slf4j
@RestController
@RequestMapping("/say")
public class SayController {
    private static final int NUMBVALUE0 = 0;
    private static final int NUMBVALUE1 = 1;
    private static final int NUMBVALUE2 = 2;
    private static final int NUMBVALUE5 = 5;

    /**
     * <p>description : 测试获取姓名</p>
     * <p>create   on : 2018-09-05 18:18:53</p>
     *
     * @param userNumber 用户id
     * @return java.lang.String 修改结果
     *
     * @author jerryniu
     * @version 1.0.0
     */
    @Operation(summary = "获取用户姓名", description = "用用户ID获取用户姓名: 仅1和2有正确返回")
    @GetMapping("/getUserName")
    public String getUserName(@Parameter(description = "用户ID # Integer", required = true) @RequestParam int userNumber) {
        if (userNumber == NUMBVALUE1) {
            return "张三丰";
        } else if (userNumber == NUMBVALUE2) {
            return "慕容复";
        } else {
            return "未知";
        }
    }

    /**
     * <p>description : 测试修改用户密码</p>
     * <p>create   on : 2018-09-05 18:18:02</p>
     *
     * @param userId 用户id
     * @param password 用户原密码
     * @param newPassword 用户新密码
     * @return java.lang.String 修改结果
     *
     * @author jerryniu
     * @version 1.0.0
     */
    @Operation(summary = "修改用户密码", description = "根据用户id修改密码<br>新旧密码不能相同<br>用户ID必须在0与5之间")
    @PostMapping("/updatePassword")
    public String updatePassword(
            @Parameter(description = "用户ID # Integer", required = true) int userId,
            @Parameter(description = "旧密码 # String", required = true) String password,
            @Parameter(description = "新密码 # String", required = true) String newPassword) {
        if (userId <= NUMBVALUE0 || userId > NUMBVALUE5) {
            return "未知的用户";
        }
        if (StringUtils.isEmpty(password) || StringUtils.isEmpty(newPassword)) {
            return "密码不能为空";
        }
        if (password.equals(newPassword)) {
            return "新旧密码不能相同";
        }
        return "密码修改成功!";
    }
}
