package com.shaoyi.springaopdemo.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@Aspect
@Order(1)
public class AspectDemo4 {
    @Pointcut("execution(* com.shaoyi.springaopdemo.controller.*.*(..))")
    private void pt(){}

    @Before("pt()")
    public void doBefore(){
        log.info("执行 AspectDemo4 -> Before方法");
    }

    @After("pt()")
    public void doAfter(){
        log.info("执行 AspectDemo4 -> After方法");
    }
}
