package com.shaoyi.springtrans.controller;

import com.shaoyi.springtrans.service.LogService;
import com.shaoyi.springtrans.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

@Slf4j
@RequestMapping("/trans")
@RestController
public class TransactionController {
    @Autowired
    private UserService userService;

    @Autowired
    private LogService logInfoService;

    @Transactional
    @RequestMapping("/registry")
    public String registry(String name,String password){
        //⽤⼾注册
        userService.registryUser(name,password);
        log.info("用户数据插入成功");

        //强制出现异常
        int a = 10 / 0;
        return " 注册成功 ";
    }

    @Transactional
    @RequestMapping("/r2")
    public String r2(String name,String password) throws IOException {
        //⽤⼾注册
        userService.registryUser(name,password);
        log.info("用户数据插入成功");

        //@Transactional默认只在遇到运行时异常和Error时才会回滚，非运行时异常不回滚，可以通过设置rollbackFor来指定回滚的异常类型
        if(true){
            throw new IOException();
        }

        return " r2 ";
    }

    @Transactional(rollbackFor = Exception.class)
    @RequestMapping("/r3")
    public String r3(String name,String password) throws IOException {
        //⽤⼾注册
        userService.registryUser(name,password);
        log.info("用户数据插入成功");

        //@Transactional默认只在遇到运行时异常和Error时才会回滚，非运行时异常不回滚，可以通过设置rollbackFor来指定回滚的异常类型
        if(true){
            throw new IOException();
        }

        return " r2 ";
    }

    //事务隔离级别
    //Spring 中事务隔离级别有5种:
    //1.Isolation.DEFAULT:以连接的数据库的事务隔离级别为主.
    //2.Isolation.READ_UNCOMMITTED:读未提交,对应SQL标准中READ UNCOMMITTED
    //3.Isolation.READ_COMMITTED:读已提交,对应SQL标准中READ COMMITTED
    //4.Isolation.REPEATABLE_READ:可重复读,对应SQL标准中REPEATABLE READ
    //5.Isolation.SERIALIZABLE:串⾏化,对应SQL标准中SERIALIZABLE

    //Spring中事务隔离级别可以通过@Transactional中的isolation属性来指定
    @Transactional(isolation = Isolation.READ_COMMITTED)
    @RequestMapping("/r4")
    public String r4(String name,String password) throws IOException {
        //⽤⼾注册
        userService.registryUser(name,password);
        log.info("用户数据插入成功");

        //@Transactional默认只在遇到运行时异常和Error时才会回滚，非运行时异常不回滚，可以通过设置rollbackFor来指定回滚的异常类型
        if(true){
            throw new IOException();
        }

        return " r2 ";
    }

    //事务传播机制：多个事务方法存在调用关系时，事务是如何在这些方法间进行传播的
    //Spring 事务传播机制有以下7种：
    //1.Propagation.REQUIRED:默认的事务传播级别.如果当前存在事务,则加⼊该事务.如果当前没有事务,则创建⼀个新的事务.
    //2.Propagation.SUPPORTS:如果当前存在事务,则加⼊该事务.如果当前没有事务,则以⾮事务的⽅式继续运⾏.
    //3.Propagation.MANDATORY:强制性.如果当前存在事务,则加⼊该事务.如果当前没有事务,则抛出异常.
    //4.Propagation.REQUIRES_NEW:创建⼀个新的事务.如果当前存在事务,则把当前事务挂起.也就是说不管外部⽅法是否开启事务,Propagation.REQUIRES_NEW修饰的内部⽅法都会新开启⾃⼰的事务,且开启的事务相互独⽴,互不⼲扰.
    //5.Propagation.NOT_SUPPORTED:以⾮事务⽅式运⾏,如果当前存在事务,则把当前事务挂起(不⽤).
    //6.Propagation.NEVER:以⾮事务⽅式运⾏,如果当前存在事务,则抛出异常.
    //7.Propagation.NESTED:如果当前存在事务,则创建⼀个事务作为当前事务的嵌套事务来运⾏.如果当前没有事务,则该取值等价于PROPAGATION_REQUIRED.

    //@Transactional注解支持事务传播机制的设置，通过propagation属性来指定传播行为
    @Transactional
    @RequestMapping("/r5")
    public String r5(String name, String password) throws IOException {
        //用户注册
        userService.registryUser(name,password);
        logInfoService.insertLog(name, "用户注册");
        return "注册成功";
    }
}
