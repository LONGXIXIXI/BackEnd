package com.shaoyi.springaopdemo.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.*;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
@Order(3)
public class AspectDemo2 {
    //通过@PiontCut注解把公共的切点表达式提取出来，需要时应用该切点表达式即可
    //当切点定义使用private修饰时，仅能在当前切面类中使用，当其他切面也要是要当前切点定义时，就需要把private改为public，引用方式为：全限定类名.方法名()
    @Pointcut("execution(* com.shaoyi.springaopdemo.controller.*.*(..))")
    private void pt(){}

    @Before("pt()")
    public void doBefore(){
       log.info("执行 AspectDemo2 -> Before方法");
    }

    @After("pt()")
    public void doAfter(){
        log.info("执行 AspectDemo2 -> After方法");
    }

//    @AfterReturning("pt()")
//    public void doAfterReturning(){
//        log.info("执行AfterReturning方法");
//    }
//
//    @AfterThrowing("pt()")
//    public void doAfterThrowing(){
//        log.info("执行AfterThrowing方法");
//    }
//
//
//    @Around("pt()")
//    public Object doAround(ProceedingJoinPoint joinPoint) throws Throwable {
//        log.info("Around⽅法开始执⾏ ");
//        Object result = joinPoint.proceed();
//        log.info("Around⽅法结束执⾏ ");
//        return result;
//    }

}
