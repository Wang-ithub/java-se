package com.itheima.test;

import java.util.Scanner;

public class Test1 {
    public static void main(String[] args) {
        //键盘录入一个三位数，将其拆分为个位，十位，百位后，打印在控制台

        Scanner sc = new Scanner(System.in);
        int a=sc.nextInt();

        int b=a%10;
        int c=a/10%10;
        int d=a/100%10;

        System.out.println("个位是："+b);
        System.out.println("十位是："+c);
        System.out.println("百位是："+d);
    }
}
