package com.shaoyi.springprincipledemo;

import com.shaoyi.autoconfig.BiteConfig;
import com.shaoyi.springprincipledemo.pojo.Dog;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.ComponentScan;

@ComponentScan("com.shaoyi.autoconfig")
@SpringBootTest
class SpringPrincipleDemoApplicationTests {
    @Autowired
    private ApplicationContext context;

    @Test
    void contextLoads() {
//        Dog dog1 = context.getBean(Dog.class);
//        dog1.setName("旺财");
//        System.out.println(dog1);
//        System.out.println(dog1.getName());
//
//        Dog dog2 = context.getBean(Dog.class);
//        System.out.println(dog2);
//        System.out.println(dog2.getName());

        BiteConfig biteConfig = context.getBean(BiteConfig.class);
        System.out.println(biteConfig);
    }

}
