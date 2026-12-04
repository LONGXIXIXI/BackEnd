package com.shaoyi.springaopdemo.proxy;

import net.sf.cglib.proxy.Enhancer;

import java.lang.reflect.Proxy;

public class DynamicMain {
    public static void main(String[] args) {
        //JDK动态代理
//        HouseSubject target = new RealHouseSubject();
//        //创建一个代理类：通过被代理类、被代理实现的接口、方法调用处理器来创建
//        HouseSubject proxy = (HouseSubject) Proxy.newProxyInstance(
//                target.getClass().getClassLoader(),
//                new Class[]{HouseSubject.class},
//                new JDKInvocationHandler(target));
//
//        proxy.rentHouse();


        //CGLIB动态代理
        HouseSubject target = new RealHouseSubject();
        HouseSubject proxy = (HouseSubject)Enhancer.create(target.getClass(),new CGLIBInterceptor(target));
        proxy.rentHouse();
    }
}
