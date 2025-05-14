package com.itheima.test;

import java.util.Scanner;

public class Test9 {
    public static void main(String[] args) {
        /*键盘录入星期数--
        输出工作日 休息日
         */
        //键盘录入星期数
        Scanner sc = new Scanner(System.in);
        System.out.println("键盘录入星期数");
        int a = sc.nextInt();
        //利用switch进行输出
        switch (a){
            //目前由于JDK版本太低，用不了这种用法，等晚几天给它重新安装一下
            case 1,2,3,4,5-> System.out.println("工作日");
            case 6,7-> System.out.println("休息日");
            default -> System.out.println("输入错误");
        }

    }
}
