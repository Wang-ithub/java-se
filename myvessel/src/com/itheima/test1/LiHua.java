package com.itheima.test1;

public class LiHua extends Cat{
    public LiHua() {
    }

    public LiHua(String name, int age) {
        super(name, age);
    }

    @Override
    public void eat() {
        System.out.println("一只叫"+this.getName()+"的，"+this.getAge()+"岁的狸花猫，正在吃鱼");
    }
}
