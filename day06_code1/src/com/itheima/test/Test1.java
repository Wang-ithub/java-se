package com.itheima.test;

public class Test1 {
    public static void main(String[] args) {
        //需求：定义一个方法，求长方形周长
        //调用方法
        getLenght(1.2,0.5);
    }
    //定义方法
    public static void getLenght(double len, double width) {
        double result =(len + width)*2;
        System.out.println(result);
    }
}
