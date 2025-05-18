package com.itheima.test;

import java.util.Random;

public class Test12 {
    public static void main(String[] args) {
        /*生成验证码
        长度为5
        4个字母（不管大小写），1个数字
        数字的位置随机
         */


        Random r = new Random();

        StringBuilder sb = new StringBuilder();

        //查表法随机生成4个字母
        char[] zmArr = {'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i',
                'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's',
                't', 'u', 'v', 'w', 'x', 'y', 'z', 'A', 'B', 'C',
                'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M',
                'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W',
                'X', 'Y', 'Z'};

        //存验证码
        char[] yzmArr = new char[5];

        for (int i = 0; i < yzmArr.length - 1; i++) {
            //把随机生成的字母存到验证码数组中
            yzmArr[i] = zmArr[r.nextInt(52)];
        }

        //随机生成一个数字，存到验证码数组中
        yzmArr[yzmArr.length-1]=(char)(r.nextInt(10)+48);


        char temp;
        //打乱验证码数组中的内容
        for (int i = 0; i < yzmArr.length; i++) {
            int index=r.nextInt(yzmArr.length);
            temp=yzmArr[index];
            yzmArr[index]=yzmArr[i];
            yzmArr[i]=temp;
        }
        //将验证码数组转化为字符串输出
        System.out.println(new String(yzmArr));


    }
}
