package com.itheima.test;

import java.util.Random;

public class Test6 {
    public static void main(String[] args) {
        char[] arr = new char[52];
        //循环遍历将字母存入数组
        for (int i = 0; i < arr.length; i++) {
            if(i<=25){
                arr[i]=(char)(i+'a');
            }else{
                arr[i]=(char)(i-26+'A');
            }
        }
        //输出看下
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");
        }
        System.out.println();
        //随机
        Random r = new Random();
        //随即生成5个字母
        //给验证码开个头
        String code = "";
        for (int i = 0; i < 5; i++) {
            code+=arr[r.nextInt(arr.length)];
        }
        System.out.println(code);

        int number = r.nextInt(10);

        //将数字随机插入字母
        char[] charArray = code.toCharArray();
        charArray[r.nextInt(5)] = (char)(number+'0');
        System.out.println(new String(charArray));

    }
}
