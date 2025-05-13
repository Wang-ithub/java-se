package com.itheima.test;

import java.util.Scanner;

public class Test3 {
    public static void main(String[] args) {
        //键盘录入两个整数，其中一个为6输出true
        //和为6的倍数也输出true
        //都不是输出false

       while (true) {
           Scanner sc = new Scanner(System.in);
           System.out.println("请输入两个整数：");
           int sc1 = sc.nextInt();
           int sc2 = sc.nextInt();
           //定义一个布尔类型变量
           boolean a = sc1==6||sc2==6||(sc1+sc2)%6==0;
           System.out.println(a);
       }
    }
}
