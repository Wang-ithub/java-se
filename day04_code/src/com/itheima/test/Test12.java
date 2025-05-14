package com.itheima.test;

import java.util.Scanner;

public class Test12 {
    public static void main(String[] args) {
        /*键盘录入两个数字，表示一个范围
        统计这个范围内
        既能被3整除，又能被5整除的数字有多少个
         */
        //键盘录入两个数字
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入第一个数字");
        int start = sc.nextInt();
        System.out.println("请输入第二个数字");
        int end = sc.nextInt();
        //定义一个计数器
        int count=0;
        //先循环遍历找到这些数字
        for(int i = start; i<= end; i++){
            //再挑选符合要求的数字
            if(i%3==0&&i%5==0){
                //在外面定义一个计数器
                count++;
            }
        }
        System.out.println(count);
    }
}
