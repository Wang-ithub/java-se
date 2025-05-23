package com.itheima.a01abstractdemo1;

public abstract class Animal {
    //成员变量
    private String name;
    private int age;

    //构造方法

    public Animal() {
    }

    public Animal(String name, int age) {
        this.name = name;
        this.age = age;
    }


    //get/set

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }


    //成员方法
    public void drink(){
        System.out.println("喝水");
    }

    public abstract void eat();
}
