package com.itheima.a01plymorphismdemo1;

public class Cat extends Animal{
    //变量


    //构造方法

    public Cat() {
    }

    public Cat(int age, String color) {
        super(age, color);
    }


    //get/set


    //方法
    @Override
    public void eat(String something) {
        System.out.println(getAge()+"岁的"+getColor()+"颜色的猫眯着眼睛侧着头吃"+something);
    }

    //看家
    public void catchMouse(){
        System.out.println("猫抓老鼠");
    }
}
