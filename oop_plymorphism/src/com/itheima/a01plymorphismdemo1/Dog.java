package com.itheima.a01plymorphismdemo1;

public class Dog extends Animal {
    //变量

    //构造方法

    public Dog() {
    }

    public Dog(int age, String color) {
        super(age, color);
    }


    //get/set

    //方法

    @Override
    public void eat(String something) {
        System.out.println(getAge()+"岁的"+getColor()+"颜色的狗两只前腿死死的抱住"+something+"猛吃");
    }

    //看家
    public void lookHome(){
        System.out.println("狗在看家");
    }
}
