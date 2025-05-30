package com.itheima.mydynamicproxydemo;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

public class ProxyUtil{
/*
类的作用就是用来创建一个代理
 */
    public static Star getProxy(BigStar bigStar){
        //创建代理对象并返回
        Star proxy = (Star) Proxy.newProxyInstance(
                ProxyUtil.class.getClassLoader(),
                new Class[]{Star.class},
                new InvocationHandler() {
                    @Override
                    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
                        //代理要干的事
                        if(method.getName().equals("sing")){
                            System.out.println("收费，准备话筒");
                        }else if(method.getName().equals("dance")){
                            System.out.println("收费，准备场地");
                        }
                        //调用被代理对象的方法
                        return method.invoke(bigStar,args);
                    }
                }
        );
        return proxy;
    }
}
