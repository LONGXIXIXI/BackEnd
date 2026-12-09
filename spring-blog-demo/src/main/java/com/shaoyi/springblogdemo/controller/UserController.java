package com.shaoyi.springblogdemo.controller;

import com.shaoyi.springblogdemo.pojo.request.UserLoginRequest;
import com.shaoyi.springblogdemo.pojo.response.UserInfoResponse;
import com.shaoyi.springblogdemo.pojo.response.UserLoginResponse;
import com.shaoyi.springblogdemo.service.UserInfoService;
import jakarta.validation.constraints.NotNull;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserInfoService userInfoService;

    @RequestMapping("/login")
    public UserLoginResponse login(@Validated @RequestBody UserLoginRequest userLoginRequest) {
        log.info("用户登录，userName: {}", userLoginRequest.getUserName());
        return userInfoService.login(userLoginRequest);
    }

    @RequestMapping("/getuserinfo")
    public UserInfoResponse getUserInfo(@NotNull Integer userId) {
        return userInfoService.getUserInfo(userId);
    }

    @RequestMapping("/getauthorinfo")
    public UserInfoResponse getAuthorInfo(@NotNull Integer blogId) {
        return userInfoService.getAuthorInfo(blogId);
    }
}
