package com.itheima.test;

import java.util.Scanner;

public class Test3 {
    public static void main(String[] args) {
        /*键盘录入一个正整数x，判断该正整数是否为一个质数*/
        //思路：遍历比他小的数并判断
        /*其实遍历到小于等于他的平方根就行了，后面再说这个思路*/
        //定义一个标记,先认为是质数
        boolean flag = true;
        //键盘录入
        Scanner sc = new Scanner(System.in);
        System.out.println("键盘录入一个正整数x");
        int x = sc.nextInt();
        //遍历拿到比他小的数
        for(int i = 2; i < x; i++) {
            //再对这个数进行测试
           if(x % i == 0) {
               System.out.println("不是质数");
               //发现不是质数，改变一下标记
               flag=false;
               //是质数就直接跳出
               break;
           }
        }
        //由于两种结果到这都会直接输出不是质数，所以需要加个标记判断
        if(flag){
            System.out.println("是质数");
        }
    }
}
