package com.itheima.test;

import java.util.Scanner;

public class Test4 {
    public static void main(String[] args) {
        //三元运算符
        while(true){
            //1：键盘录入两头老虎的体重，看是否相等
            Scanner sc = new Scanner(System.in);
            System.out.println("请输入第一头老虎的体重");
            int weight1 = sc.nextInt();
            System.out.println("请输入第二头老虎的体重");
            int weight2 = sc.nextInt();
            //比较并输出
            System.out.println(weight1==weight2?"相同":"不同");
        }
    }
}
