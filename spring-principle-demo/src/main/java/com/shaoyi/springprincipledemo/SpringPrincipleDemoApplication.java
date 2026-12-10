package com.shaoyi.springprincipledemo;

import com.shaoyi.autoconfig.BiteConfig;
import com.shaoyi.autoconfig.BiteConfig2;
import com.shaoyi.autoconfig.EnableBiteConfig;
import com.shaoyi.autoconfig.MyImportSelector;
import com.shaoyi.springprincipledemo.config.BeanConfig;
import com.shaoyi.springprincipledemo.pojo.Dog;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Import;

@EnableBiteConfig
@SpringBootApplication
public class SpringPrincipleDemoApplication {

    public static void main(String[] args) {
       ApplicationContext context = SpringApplication.run(SpringPrincipleDemoApplication.class, args);

        BiteConfig biteConfig = context.getBean(BiteConfig.class);
        biteConfig.study();

        BiteConfig2 biteConfig2 = context.getBean(BiteConfig2.class);
        biteConfig2.study2();
    }

}
