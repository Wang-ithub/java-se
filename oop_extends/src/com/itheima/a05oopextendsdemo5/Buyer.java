package com.itheima.a05oopextendsdemo5;

public class Buyer extends Employce{
    //成员变量  没有新的

    //构造方法
    public Buyer() {
    }

    public Buyer(String id, String name) {
        super(id, name);
    }

    //get/set 没有新的

    //成员方法
    //工作

    @Override
    public void work() {
        System.out.println("买东西");
    }
}
