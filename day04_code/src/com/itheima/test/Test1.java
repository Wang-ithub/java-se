package com.itheima.test;

import java.util.Scanner;

public class Test1 {
    public static void main(String[] args) {
        //键盘录入女婿酒量，如果大于2斤，老丈人给出回应，反之不回应
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入女婿酒量");
        int a=sc.nextInt();
        if(a>2){
            System.out.println("小伙子很不错");
        }
    }
}
