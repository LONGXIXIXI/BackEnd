package com.shaoyi.springaopdemo.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

//当存在多个切面类时，默认按照切面类的类名字母排序：
//可以是使用@Order注解指定切面类的执行顺序，越小优先级越高

@Slf4j
@Component
@Aspect
@Order(2)
public class AspectDemo3 {
    @Pointcut("execution(* com.shaoyi.springaopdemo.controller.*.*(..))")
    private void pt(){}

    @Before("pt()")
    public void doBefore(){
        log.info("执行 AspectDemo3 -> Before方法");
    }

    @After("pt()")
    public void doAfter(){
        log.info("执行 AspectDemo3 -> After方法");
    }
}
