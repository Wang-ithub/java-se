package com.itheima.a05oopextendsdemo5;

public class Teacher extends Employce {
    //变量没有新的

    //构造方法

    public Teacher() {
    }

    public Teacher(String id, String name) {
        super(id, name);
    }

    //set/get也没有新的要写

    //成员方法
    //工作

    @Override
    public void work() {
        System.out.println("教研");
    }
}
