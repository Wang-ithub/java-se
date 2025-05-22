package com.itheima.a05oopextendsdemo5;

public class Tutor extends Employce {
    //成员变量  没有新的

    //构造方法
    public Tutor() {
    }

    public Tutor(String id, String name) {
        super(id, name);
    }

    //get/set 没有新的

    //成员方法
    //工作

    @Override
    public void work() {
        System.out.println("课后答疑");
    }
}
