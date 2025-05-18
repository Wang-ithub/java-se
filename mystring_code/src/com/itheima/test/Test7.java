package com.itheima.test;

import java.util.Scanner;

public class Test7 {
    public static void main(String[] args) {
        //给个身份证号码打印人物信息

        //362431202001011234
        //人物信息：
        //出生年月：****年**月**日
        //性别：*（倒数第二位数字 单数为男，双数为女）

        //搞个身份证号码
        //String str = "362431202001011234";

        //输入身份证号码
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入身份证号码");
        String str = sc.next();

        //截取
        String yearStr = str.substring(6,10);
        System.out.println(yearStr);
        String monthStr = str.substring(10,12);
        System.out.println(monthStr);
        String dayStr = str.substring(12,14);
        System.out.println(dayStr);
        char c=str.charAt(16);
        System.out.println(c);

        //判断男女
        //先将genderStr字符转化为数字
        String gender="";
        if((c-48)%2==0){
            //是偶数
            gender="女";
        }else{
            //是奇数
            gender="男";
        }

        //输出信息
        System.out.println("人物信息：");
        System.out.println("出生年月："+yearStr+"年"+monthStr+"月"+dayStr+"日");
        System.out.println("性别："+gender);
    }
}
