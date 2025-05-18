package com.itheima.test;

import java.util.Scanner;

public class Test5 {
    public static void main(String[] args) {
        //小写转大写
        //2653->贰陆伍叁->零零零贰陆伍叁->零佰零拾零万贰仟陆佰伍拾叁

        //键盘录入
        Scanner sc = new Scanner(System.in);
        int money;

        //判断输入是否合法
        while(true){
            //键盘录入
            System.out.println("请输入一个不超过7位数的金额");
            money = sc.nextInt();

            //判断是否合法
            if (money >= 0 && money <= 9999999) {
                break;
            }else{
                System.out.println("非法输入，请重新输入");
            }
        }

        //来个数组存大写壹到拾，用查表法找对应大小写
        String[] str = {"零", "壹", "贰", "叁", "肆", "伍", "陆", "柒", "捌", "玖", "拾"};

        //计数器
        int count = 0;

        //2653->贰陆伍叁
        //用于拼接
        String result = "";
        //循环拿到每个数字
        while (money > 0) {
            //获取个位
            int ge = money % 10;
            //计数器，计算有几位数字，下面用
            count++;
            //去掉个位
            money /= 10;
            //根据数字使用查表法
            //System.out.print(str[ge]);
            //拼接起来
            result = str[ge] + result;
        }
        System.out.println(result);

        //贰陆伍叁->零零零贰陆伍叁
        //前面补零，判断有几位数，少了多少补多少零,可以在前面循环里面计算
        //循环补零
        for (int i = 0; i < (7 - count); i++) {
            result = "零" + result;
        }
        System.out.println(result);

        //零零零贰陆伍叁->零佰零拾零万贰仟陆佰伍拾叁
        //在大写数字里面加单位
        //可以将单位按顺序存入数组，然后循环插入

        //将单位按顺序存入数组
        String[] str1 = {"佰", "拾", "万", "仟", "佰", "拾", "元",};
        //给个开头
        String str2 = "";
        //循环插入
        for (int i = 0; i < str1.length; i++) {
            //使用charAt获取result里面的字符
            str2 = str2 + result.charAt(i) + str1[i];
        }
        //输出
        System.out.println(str2);
    }
}
