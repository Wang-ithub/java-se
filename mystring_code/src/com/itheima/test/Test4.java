package com.itheima.test;

import java.util.Scanner;

public class Test4 {
    public static void main(String[] args) {
        /*定义一个方法，实现字符串反转
        键盘录入一个字符串，调用该方法后，在控制台输出结果
        例如：键盘录入abc
        输出结果：cba
         */

        //键盘录入
        Scanner sc = new Scanner(System.in);
        String str = sc.next();

        //调用方法
        String str1 = fanZhuanString(str);

        //输出
        System.out.println(str1);

    }

    public static String fanZhuanString(String str) {
        //遍历得到每一个字符，再反过来拼接
        //开个头
        String str2 = "";
        for (int i = str.length()-1; i >= 0; i--) {
            char ch = str.charAt(i);
            str2 +=ch;
        }
        return str2;
    }
}
