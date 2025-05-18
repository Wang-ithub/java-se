package com.itheima.stringbuilderdemo;

import java.util.Scanner;

public class StringBuilderDemo3 {
    public static void main(String[] args) {
        //使用StringBuilder的场景
        //字符串的拼接和反转

        /*键盘接收一个字符串，程序判断该字符串是否是对称字符串*/

        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个字符串");
        String str = sc.next();

        //使用StringBuilder得到反转的字符串
        Boolean result = new StringBuilder().append(str).reverse().toString().equals(str);

        //判断
        if(result){
            System.out.println("对称");
        }else{
            System.out.println("不对称");
        }

    }
}
