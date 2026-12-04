package com.shaoyi.springaopdemo.proxy;

import net.sf.cglib.proxy.MethodInterceptor;
import net.sf.cglib.proxy.MethodProxy;

import java.lang.reflect.Method;


public class CGLIBInterceptor implements MethodInterceptor {
    private Object target;

    public CGLIBInterceptor(Object target) {
        this.target = target;
    }

    @Override
    public Object intercept(Object obj, Method method, Object[] args, MethodProxy proxy) throws Throwable {
        System.out.println("我是CGLIB代理，开始代理");
        Object result = method.invoke(target,args);
        System.out.println("我是CGLIB代理，结束代理");
        return result;
    }
}
