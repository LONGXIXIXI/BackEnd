package com.shaoyi.springprincipledemo.controller;

import com.shaoyi.springprincipledemo.pojo.Dog;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/dog")
public class DogController {
    @Autowired
    private ApplicationContext context;

    @Autowired
    private Dog singleDog;

    @Autowired
    private Dog prototypeDog;

    @Autowired
    private Dog requestDog;

    @Autowired
    private Dog sessionDog;

    @Autowired
    private Dog applicationDog;

    @RequestMapping("/single")
    public String single(){
        Dog contextDog = context.getBean("singleDog", Dog.class);
        return "dog:" + singleDog.toString() + ", contextDog:" + contextDog.toString();

    }

    @RequestMapping("/prototype")
    public String prototype(){
        Dog contextDog = context.getBean("prototypeDog", Dog.class);
        return "dog:" + prototypeDog.toString() + ", contextDog:" + contextDog.toString();
    }

    @RequestMapping("/request")
    public String request(){
        Dog contextDog = context.getBean("requestDog", Dog.class);
        return "dog:" + requestDog.toString() + ", contextDog:" + contextDog.toString();
    }

    @RequestMapping("/session")
    public String session(){
        Dog contextDog = context.getBean("sessionDog", Dog.class);
        return "dog:" + sessionDog.toString() + ", contextDog:" + contextDog.toString();
    }

    @RequestMapping("/application")
    public String application(){
        Dog contextDog = context.getBean("applicationDog",  Dog.class);
        return "dog:" + applicationDog.toString() + ", contextDog:" + contextDog.toString();
    }




}
