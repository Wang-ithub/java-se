package com.itheima.test;

import java.util.Scanner;

public class Test1 {
    public static void main(String[] args) {
        /*已知正确的用户名和密码，请用程序实现模拟用户登录。
        总共给三次机会，登录之后，给出相应的提示
         */
        //分析
        //先给出正确的用户名和密码
        String rightName="xixi";
        String rightPassword="123456";

        //键盘录入模拟登录
        Scanner sc=new Scanner(System.in);


        //判断是否正确
        //循环给3次机会
        for (int i = 0; i < 3; i++) {
            //提示
            System.out.println("请输入用户名");
            String str1=sc.next();
            //提示
            System.out.println("请输入密码");
            String str2=sc.next();
            //可以利用string类里面的方法
            if(str1.equals(rightName)&&str2.equals(rightPassword)){
                //相同
                System.out.println("登陆成功");
                break;
            }else{
                //不相同
                //根据还有几次机会给出不同的提示
                if(i==2){
                    System.out.println("登陆失败，账户"+rightName+"被锁定");
                }else{
                    System.out.println("输入用户名或密码有误，请重新登录，你还有"+(2-i)+"次机会");
                }
            }
        }
    }
}
