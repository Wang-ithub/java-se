package com.itheima.test;

import java.util.Scanner;

public class Test6 {
    public static void main(String[] args) {
        //手机号屏蔽

        //13712344321->137****4321
        //String str="13712344321";

        //键盘录入电话号码
        Scanner sc=new Scanner(System.in);
        //提示
        System.out.println("请输入电话号码");
        String str=sc.next();

        //使用String截取的方法 字符串名.substring（beginIndex，endIndex）
        //截取前面
        String str1=str.substring(0,3);
        //System.out.println(str1);
        //截取后面
        String str2=str.substring(7);
        //System.out.println(str2);

        //连接，中间用****
        String str3=str1+"****"+str2;
        System.out.println(str3);

    }
}
