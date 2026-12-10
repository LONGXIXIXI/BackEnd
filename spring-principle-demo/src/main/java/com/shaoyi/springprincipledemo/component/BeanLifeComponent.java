package com.shaoyi.springprincipledemo.component;

import com.shaoyi.springprincipledemo.pojo.Dog;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.BeanNameAware;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

//@Component
//public class BeanLifeComponent implements BeanNameAware {
//    private Dog dog;
//
//    public BeanLifeComponent(){
//        System.out.println("执行构造方法");
//    }
//
//    @Autowired
//    public void setDog(Dog dog) {
//        this.dog = dog;
//        System.out.println("执行了 Setter 方法");
//    }
//
//    @Override
//    public void setBeanName(String name) {
//        System.out.println("执行了 setBeanName 方法" + name);
//    }
//
//    @PostConstruct
//    public void init(){
//        System.out.println("执行init方法");
//    }
//
//    public void use(){
//        System.out.println("执行use方法");
//    }
//
//    @PreDestroy
//    public void destroy(){
//        System.out.println("执行destroy方法");
//    }
//
//
//}
