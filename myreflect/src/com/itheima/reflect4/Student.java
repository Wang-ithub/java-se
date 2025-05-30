package com.itheima.reflect4;

public class Student {
    private String name;
    private int age;

    public Student() {
    }

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    /**
     * 获取
     * @return name
     */
    public String getName() {
        return name;
    }

    /**
     * 设置
     * @param name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * 获取
     * @return age
     */
    public int getAge() {
        return age;
    }

    /**
     * 设置
     * @param age
     */
    public void setAge(int age) {
        this.age = age;
    }


    public void show() {
        System.out.println("我是一个学生");
    }

    public void show(String name) {
        System.out.println("我是一个学生，我的名字是：" + name);
    }

    public String eat(String food) {
        System.out.println("我在吃" + food);
        return "***";
    }


    private void eat(String food, int num) throws RuntimeException {
        System.out.println("我在吃" + food + "，数量是：" + num);
    }

    public String toString() {
        return "Student{name = " + name + ", age = " + age + "}";
    }
}
