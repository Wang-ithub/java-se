package com.itheima.test;

import java.util.Scanner;

public class Test1 {
    public static void main(String[] args) {
        /*机票价格按照淡季旺季，头等舱和经济舱收费，输入机票原价，月份和头等舱或经济舱
        按照如下规则计算机票价格，旺季（5~10月）头等舱9折，经济舱8.5折，
        淡季（11月到来年4月）头等舱7折，经济舱6.5折
         */
        //分析：
        //1.键盘输入机票原价，月份和头等舱或经济舱
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入机票原价");
        double money = sc.nextInt();
        System.out.println("请输入月份");
        int month = sc.nextInt();
        System.out.println("请选择头等舱或经济舱，头等舱：1 经济舱：2");
        int vip = sc.nextInt();
        //定义一个变量用来表示优惠后的价钱
        double newMoney = 0;
        //判断月份
        if(month>=5&&month<=10){
            //判断座位类型
            // newMoney=getMoney2(money,vip,0.9,0.85);
            if (vip == 1) {
                    newMoney=money * 0.9;
                } else if (vip == 2) {
                    newMoney=money * 8.5;
                } else {
                    System.out.println("舱等级输入错误");
                }
        } else if ((month>=11&&month<=12)||(month>=1&&month<=4)) {
            //判断座位类型
            // newMoney=getMoney2(money,vip,0.7,0.65);
                if (vip == 1) {
                    newMoney=money * 0.7;
                } else if (vip == 2) {
                    newMoney=money * 0.65;
               } else {
                    System.out.println("舱等级输入错误");
                }
        }else {
            System.out.println("月份输入错误");
        }
        //调用方法
//        double newMoney = getMoney2(money, month, vip);
        //输出优惠后的价格
        System.out.println(newMoney);
    }

    //2.写一个方法计算机票价格
    /*按照如下规则计算机票价格，旺季（5~10月）头等舱9折，经济舱8.5折，
        淡季（11月到来年4月）头等舱7折，经济舱6.5折*/
//    public static double getMoney(double money, int month, int vip) {
//        //先根据淡季旺季来区分
//        //定义一个变量用来表示优惠后的价钱
//        double newMoney = 0;
//        switch (month) {
//            case 5:
//            case 6:
//            case 7:
//            case 8:
//            case 9:
//            case 10:
//                //再根据是否为头等舱来计算
////                newMoney=getMoney2(money,vip,0.9,0.85);
//                if (vip == 1) {
//                    newMoney=money * 0.9;
//                } else if (vip == 2) {
//                    newMoney=money * 8.5;
//                } else {
//                    System.out.println("舱等级输入错误");
//                }
//                break;
//            case 11:
//            case 12:
//            case 1:
//            case 2:
//            case 3:
//            case 4:
//                //再根据是否为头等舱来计算
//      //          newMoney=getMoney2(money,vip,0.7,0.65);
//                if (vip == 1) {
//                    newMoney=money * 0.7;
//                } else if (vip == 2) {
//                    newMoney=money * 0.65;
//                } else {
//                    System.out.println("舱等级输入错误");
//                }
//                break;
//            default:
//                System.out.println("月份输入错误！");
//                break;
//        }
//        return newMoney;
//    }
    //抽取相同的功能写个方法，上面方便调用
    public static double getMoney2(double money,  int vip,double vip1, double vip2) {
        double newMoney = 0;
        if (vip == 1) {
            newMoney=money * vip1;
        } else if (vip == 2) {
            newMoney=money * vip2;
        } else {
            System.out.println("舱等级输入错误");
        }
        return newMoney;
    }
}
