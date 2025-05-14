package com.itheima.test;

import java.util.Scanner;

public class Test14 {
    public static void main(String[] args) {
        /*给你一个整数x，
        如果x是一个回文整数，打印true，否则返回false
        回文数是从左往右和从右往左读起来一样的
        eg：121
         */
        //思路：把数字倒过来和原数字比较就行了
        //记录到过来之后的值
        int num=0;
        //先键盘录入一个数字
        Scanner sc = new Scanner(System.in);
        System.out.println("先键盘录入一个数字");
        int x = sc.nextInt();
        //复制一份x，用于最后的比较
        int temp =x;
        //先得到倒过来的数字，不知道有几位数字，所以用循环
        while(x>0){
            //先得到个位
            int ge=x%10;
            //再修改x的值
            x/=10;
            //并开始记录倒过来的x
            num=num*10+ge;
        }
        System.out.println(num);
        //再进行比较
        if(num== temp){
            System.out.println(true);
        }else {
            System.out.println(false);
        }
    }
}
