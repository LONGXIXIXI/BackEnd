package com.shaoyi.springaopdemo.controller;

import com.shaoyi.springaopdemo.aspect.MyAspect;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RequestMapping("/user")
@RestController
public class UserController {
    @RequestMapping("/u1")
    public String u1(){
        log.info("执行u1方法");
        return "u1";
    }
    @MyAspect
    @RequestMapping("/u2")
    public Integer u2(){
        log.info("执行u2方法");
        return 10;
    }
}
