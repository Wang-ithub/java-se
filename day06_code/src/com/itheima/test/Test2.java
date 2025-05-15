package com.itheima.test;

public class Test2 {
    public static void main(String[] args) {
        //定一个方法求圆的面积，并将结果在方法中打印
        //调用方法
        getArea(1);
    }
    //定义方法
    public static void getArea(double r) {
        double pai=3.14;
        double result =pai*r*r;
        System.out.println(result);
    }
}
