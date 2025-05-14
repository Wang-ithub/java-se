package com.itheima.test;

import java.util.Scanner;

public class Test6 {
    public static void main(String[] args) {
        /*商场有会员制，根据不同的会员有不同的折扣
        假设商品总价为1000
        键盘录入会员级别，并计算出实际支付的钱
        会员一级，打9折
        会员二级，打8折
        会员三级，打7折
        非会员，不打折
         */
        int price =1000;
        while(true){
            //键盘录入会员级别
            Scanner sc = new Scanner(System.in);
            System.out.println("键盘录入会员级别");
            int vip = sc.nextInt();
            //判断
            if(vip ==1){
                System.out.println(price *0.9);
            }else if(vip ==2){
                System.out.println(price *0.8);
            }else if(vip ==3){
                System.out.println(price *0.7);
            }else{
                System.out.println("非会员1000");
            }
        }

    }
}
