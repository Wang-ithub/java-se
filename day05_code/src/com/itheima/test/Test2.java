package com.itheima.test;

import java.util.Scanner;

public class Test2 {
    public static void main(String[] args) {
        /*键盘录入一个大于等于2的整数x，计算并返回x的算术平方根
        结果只保留整数部分，小数部分将被舍去
         */
        //思路：循环遍历找到符合要求的数字，就是x的算术平方根
        //键盘录入
        Scanner sc = new Scanner(System.in);
        System.out.println("键盘录入一个大于等于2的整数x");
        int x = sc.nextInt();
        //遍历
        for(int i = 1; i <= x; i++) {
            //筛选
            if(i*i<=x&&(i+1)*(i+1)>x){
                System.out.println("x的算术平方根是："+i);
                //一旦找到就跳出，减少代码运行效率
                break;
            }
        }
    }
}
