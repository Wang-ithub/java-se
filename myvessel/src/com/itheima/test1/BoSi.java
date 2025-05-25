package com.itheima.test1;

public class BoSi extends Cat{
    public BoSi() {
    }

    public BoSi(String name, int age) {
        super(name, age);
    }

    @Override
    public void eat() {
        System.out.println("一只叫"+this.getName()+"的，"+this.getAge()+"岁的波斯猫，正在吃小饼干");
    }
}
