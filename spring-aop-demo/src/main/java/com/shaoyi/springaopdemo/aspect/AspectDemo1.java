package com.shaoyi.springaopdemo.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
public class AspectDemo1 {
//    //前置通知
//    @Before("execution(* com.shaoyi.springaopdemo.controller.*.*(..))")
//    public void doBefore(){
//       log.info("执行Before方法");
//    }
//
//    //后置通知
//    @After("execution(* com.shaoyi.springaopdemo.controller.*.*(..))")
//    public void doAfter(){
//        log.info("执行After方法");
//    }
//
//    //返回后通知
//    @AfterReturning("execution(* com.shaoyi.springaopdemo.controller.*.*(..))")
//    public void doAfterReturning(){
//        log.info("执行AfterReturning方法");
//    }
//
//    //异常后通知
//    @AfterThrowing("execution(* com.shaoyi.springaopdemo.controller.*.*(..))")
//    public void doAfterThrowing(){
//        log.info("执行AfterThrowing方法");
//    }
//
//    //添加环绕通知
//    @Around("execution(* com.shaoyi.springaopdemo.controller.*.*(..))")
//    public Object doAround(ProceedingJoinPoint joinPoint) throws Throwable {
//        log.info("Around⽅法开始执⾏ ");
//        Object result = joinPoint.proceed();
//        log.info("Around⽅法结束执⾏ ");
//        return result;
//    }


}
