package com.itheima.test;

import java.util.Scanner;

public class Test3{
    public static void main(String[] args) {
        /*用户在超市买东西，商品总价为600
        键盘录入一个整数表示用户实际支付的钱
        如果付款大于600，表示支付成功，否则支付失败
         */
        //键盘录入一个整数
        Scanner sc = new Scanner(System.in);
        System.out.println("输入一个整数表示用户支付的钱");
        int money=sc.nextInt();
        //开始判断
        if(money>=600){
            System.out.println("支付成功");
        }
        else{
            System.out.println("支付失败");
        }
    }
}
