package com.itheima.test;

import java.util.Scanner;

public class Test9case2 {
    public static void main(String[] args) {
        /*键盘录入一个字符串
        要求1：长度小于等于9
        要求2：只能是数字
        将内容变成罗马数字
        下面是将阿拉伯数字跟罗马数字的对比关系
        I II III IV V VI VII VIII IX X
        注意点：
        罗马数字里面是没有0的
        如果键盘录入的数字包含0，可以变成""*/

        Scanner sc = new Scanner(System.in);
        StringBuilder sb = new StringBuilder();

        String str;

        //要求1：长度小于等于9
        //要求2：只能是数字
        while (true) {
            //键盘录入一个字符串
            System.out.println("Enter a string");
            str = sc.next();
            //判断
            if (str.length() <= 9 && contain(str)) {
                break;
            } else {
                System.out.println("不符合要求，请重新输入");
            }
        }

        int num = 0;
        //将内容变成罗马数字
        for (int i = 0; i < str.length(); i++) {
            //转化为数字
            num = str.charAt(i) - 48;
            //数字变罗马,这里使用switch语句
            String str1 = toLuoMa1(num);
            //StringBuilder连接
            sb.append(str1);
        }

        //连接好了以字符串输出
        System.out.println(sb.toString());


    }

    //将内容变成罗马数字
    public static String toLuoMa(int num) {
        //下面是将阿拉伯数字跟罗马数字的对比关系
        //I II III IV V VI VII VIII IX X

        //定义一个数组存储罗马数字
        String[] c = {",", "I", "e", "s", "4", "w", "l", "q", "b", "j"};
        //返回对应索引的罗马数字
        return c[num];
    }

    //判断
    public static boolean contain(String str) {
        //把字符串里面每一个字符拿出来，判断一下是不是数字
        for (int i = 0; i < str.length(); i++) {
            //判断是不是数字
            if (str.charAt(i) < '0' || str.charAt(i) > '9') {
                //符合要求，可以继续往下进行
                return false;
            }
        }
        return true;
    }

    //switch语句
    public static String toLuoMa1(int num) {
        //",", "I", "e", "s", "4", "w", "l", "q", "b", "j"
        String str=switch (num) {
           case 1->"I";
           case 2->"E";
           case 3->"S";
           case 4->"4";
           case 5->"w";
           case 6->"l";
           case 7->"q";
           case 8->"b";
           case 9->"j";
           default->"";
        };//注意这种新形式后面要加；
        return str;
    }
}
