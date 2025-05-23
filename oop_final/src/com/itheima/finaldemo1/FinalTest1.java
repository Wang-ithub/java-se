package com.itheima.finaldemo1;

public class FinalTest1 {

    private static final String NAME="zhangsan";

    public static void main(String[] args) {
        //理解final


        //修饰变量 不能被修改了，变成常量
        //修饰基本数据类型就是变量的值不能被修改
        //修饰引用数据库类型就是地址不能被修改
        //可以总结为被修饰的变量内存的东西不能被修改
        final int[] arr={1,2,3,4,5,6,7,8,9};

        System.out.println(NAME);

        //修饰方法 不能被重写


        //修饰类 不能被继承


    }
}
