package com.shaoyi.springaopdemo.controller;


import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RequestMapping("/test")
@RestController
public class TestController {
    @RequestMapping("/t1")
    public String t1(){
        log.info("执行t1方法");
        return "t1";
    }

    @RequestMapping("/t2")
    public Integer t2(){
        log.info("执行t2方法");
        int a = 10 / 0;
        return 10;
    }

    @RequestMapping("/t3")
    public boolean t3(){
        log.info("执行t3方法");
        return true;
    }

}
