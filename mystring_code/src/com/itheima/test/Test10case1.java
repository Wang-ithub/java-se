package com.itheima.test;

public class Test10case1 {
    public static void main(String[] args) {
        /*给定两个字符串，A和B。
        A的旋转操作就是将A最左边的字符移动到最右边。
        例如，若A='abcde'，在移动一次之后结果就是'bcdea'。
        如果在若干次旋转操作之后，A能变成B，那么返回True。
        若不能匹配成功，则返回false。
         */

        //定义两个字符串
        String str1 = "abcde";
        String str2 = "dceab";

        //输出
        System.out.println(contain(str1, str2));

    }

    //A的旋转操作
    public static String rotate(String str) {
        //A='abcde'->'bcdea'
        //可以截取在拼接
        String str1 = str.substring(0, 1);
        String str2 = str.substring(1, str.length());
        return str2 + str1;
    }

    //判断
    public static boolean contain(String str1, String str2) {
        //循环，旋转一次判断一次
        for (int i = 0; i < str1.length(); i++) {
            //判断
            if(str1.equals(str2)){
                return true;
            }
            //A的旋转操作
            str1=rotate(str1);
        }
        return false;
    }
}
