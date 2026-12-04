package com.shaoyi.springaopdemo.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@Aspect
public class AspectDemo5 {
    @Before("@annotation(com.shaoyi.springaopdemo.aspect.MyAspect)")
    public void before(){
        log.info("MyAspect -> before ...");
    }

    @After("@annotation(com.shaoyi.springaopdemo.aspect.MyAspect)")
    public void after(){
        log.info("MyAspect -> after ...");
    }
}
