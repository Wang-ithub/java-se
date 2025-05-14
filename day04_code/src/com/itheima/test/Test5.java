package com.itheima.test;

import java.util.Scanner;

public class Test5 {
    public static void main(String[] args) {
        /*根据不同的分数送不同的礼物
        95~100，自行车
        90~94，游乐场玩一天
        80~89，变形金刚一个
        80以下，打一顿
         */

        while (true) {
            //键盘录入一个分数
            Scanner sc = new Scanner(System.in);
            System.out.println("键盘录入一个分数");
            int score = sc.nextInt();
            if (score >= 0 && score <= 100) {
                if (score >= 95 && score <= 100) {
                    System.out.println("自行车");
                } else if (score >= 90 && score <= 94) {
                    System.out.println("游乐场玩一天");
                } else if (score >= 80 && score <= 89) {
                    System.out.println("变形金刚一个");
                } else{
                    System.out.println("打一顿");
                }
            } else {
                System.out.println("输入错误");
            }

        }
    }
}
