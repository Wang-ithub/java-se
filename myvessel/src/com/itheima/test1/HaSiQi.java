package com.itheima.test1;

public class HaSiQi extends Dog{

    @Override
    public void eat() {
        System.out.println("一只叫"+this.getName()+"的，"+this.getAge()+"岁的哈士奇，正在吃骨头，边吃边拆家");
    }
}
