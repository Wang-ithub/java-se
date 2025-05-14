package com.itheima.test;

import java.util.Scanner;

public class Test4 {
    public static void main(String[] args) {
        /*假设电影院售卖了100张票，票的序号为1~100
        其中奇数坐左边，偶数坐右边
        键盘录入一个整数表示电影票的票号
        根据不同情况，给出不同的的提示
         */
        //键盘录入一个整数表示电影票的票号
        Scanner sc = new Scanner(System.in);
        System.out.println("键盘录入一个整数表示电影票的票号");
        int ticket = sc.nextInt();
        //判断
        if(ticket >0&& ticket <=100){
            if(ticket %2==0){
                System.out.println("坐右边");
            }else{
                System.out.println("坐左边");
            }
        }
        System.out.println("票号输入错误");

    }
}
