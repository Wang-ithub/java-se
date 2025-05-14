package com.itheima.test;

import java.util.Scanner;

public class Test2 {
    public static void main(String[] args) {
        /*键盘录入一个整数，表示身上的钱，如果大于100
        就吃网红餐厅，反之就吃沙县小吃
        */
        //键盘录入一个整数
        Scanner sc = new Scanner(System.in);
        System.out.println("请录入身上的钱");
        int money = sc.nextInt();
        //判断是否大于100
        if(money>100){
            System.out.println("吃网红餐厅");
        }
        else{
            System.out.println("吃沙县小吃");
        }
    }
}
