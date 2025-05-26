package com.itheima.test;

import java.util.Scanner;

public class Test1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("输入 姓名-年龄");

            String s = sc.next();

            int length = s.split("-")[0].length();
            int age = 0;
            try {
                age = Integer.parseInt(s.split("-")[1]);
            } catch (NumberFormatException e) {
                System.out.println("输入年龄异常");
                e.printStackTrace();
                //throw new RuntimeException(e);
            }

            if((length>=3&&length<=10)&&(age>=18&&age<=40)){
                System.out.println("赋值成功");
                break;
            }else{
                System.out.println("违法输入");
            }
        }
    }
}
