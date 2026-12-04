package com.shaoyi.bookdemo.controller;


import com.shaoyi.bookdemo.model.UserInfo;
import com.shaoyi.bookdemo.service.UserService;
import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserService userService;

    @RequestMapping("/checkLogin")
    public boolean checkLogin() {
        return true;
    }

    @RequestMapping("/login")
    public boolean login(String userName, String password, HttpSession session){
        log.info("用户登录, name:"+ userName);
        if(!StringUtils.hasText(userName) || !StringUtils.hasText(password)){
            return false;
        }

        return userService.checkPassword(userName, password,session);
    }
}
