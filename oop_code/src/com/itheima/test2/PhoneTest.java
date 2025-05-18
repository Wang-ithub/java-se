package com.itheima.test2;

public class PhoneTest {
    public static void main(String[] args) {
        //创建建一个手机对象
        Phone p1 = new Phone();
        //set get
        p1.setName("小米");
        p1.setPrice(1999);
        System.out.println(p1.getName());
        System.out.println(p1.getPrice());

        //创建第二个手机，直接用上全参构造
        //即在创建的时候就直接赋值
        Phone p2 = new Phone("华为",2999);
        System.out.println(p2.getName());
        System.out.println(p2.getPrice());
        p2.setPrice(9999);
        System.out.println(p2.getPrice());
    }
}
