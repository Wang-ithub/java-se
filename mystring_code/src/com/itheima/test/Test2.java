package com.itheima.test;

import java.util.Scanner;

public class Test2 {
    public static void main(String[] args) {
        /*键盘录入一个字符串，统计该字符串中的大写字母字符
        ，小写字母字符，数字字符出现的次数(不考虑其他字符)
         */
        //键盘录入
        Scanner sc = new Scanner(System.in);
        String s = sc.next();

        //定义计数器
        int bigCount = 0;
        int smallCount = 0;
        int numCount = 0;

        //循环计算次数
        for (int i = 0; i < s.length(); i++) {
            //判断
            //使用 字符串.charAt(i) 来获取字符串里面对应的字符
            if(s.charAt(i) >='a' && s.charAt(i) <='z') {
                smallCount++;
            } else if (s.charAt(i)>='A'&&s.charAt(i)<='Z') {
                bigCount++;
            } else if (s.charAt(i)>='0'&&s.charAt(i)<='9') {
                numCount++;
            }
        }

        //输出
        System.out.println(smallCount);
        System.out.println(bigCount);
        System.out.println(numCount);

    }
}
