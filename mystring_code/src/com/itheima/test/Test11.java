package com.itheima.test;

import java.util.Random;
import java.util.Scanner;

public class Test11 {
    public static void main(String[] args) {
        /*键盘输入任意字符串，打乱里面的内容*/

        Random r = new Random();

        Scanner sc = new Scanner(System.in);
        System.out.println("请输入任意字符串：");
        String str = sc.next();

        //将字符串转换为字符数组
        char[] chars = str.toCharArray();

        char temp;
        //打乱字符数组中的内容
        for (int i = 0; i < chars.length; i++) {
            //交换，不是直接赋值
            int index=r.nextInt(chars.length);
            temp=chars[index];
            chars[index]=chars[i];
            chars[i]=temp;
        }

        //转化为字符串输出
        System.out.println(new String(chars));
    }
}
