package com.itheima.mydynamicproxydemo;

public class BigStar implements Star{
    private String name;
    private int age;

    @Override
    public String sing(String name) {
        System.out.println("鸡哥在唱" + name);
        return "谢谢";
    }

    @Override
    public void dance() {
        System.out.println("dance");
    }

    public BigStar() {
    }

    public BigStar(String name, int age) {
        this.name = name;
        this.age = age;
    }

    /**
     * 获取
     *
     * @return name
     */
    public String getName() {
        return name;
    }

    /**
     * 设置
     *
     * @param name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * 获取
     *
     * @return age
     */
    public int getAge() {
        return age;
    }

    /**
     * 设置
     *
     * @param age
     */
    public void setAge(int age) {
        this.age = age;
    }

    public String toString() {
        return "BigStar{name = " + name + ", age = " + age + "}";
    }
}
