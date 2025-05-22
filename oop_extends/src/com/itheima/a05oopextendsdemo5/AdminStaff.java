package com.itheima.a05oopextendsdemo5;

public class AdminStaff extends Employce{
    //成员变量  没有新的

    //构造方法
    public AdminStaff() {
    }

    public AdminStaff(String id, String name) {
        super(id, name);
    }

    //get/set 没有新的

    //成员方法
    //工作

    @Override
    public void work() {
        System.out.println("行政");
    }
}
