package com.itheima.stringdemo;

public class StringDemo1 {
    public static void main(String[] args) {

        //定义字符串，用不同的方式
        //直接赋值
        String str="abc";
        //new
        String str1=new String("Abc");
        //字符数组进行赋值
        char[] chars={'a','b','c'};
        String str2=new String(chars);
        System.out.println(str2);
        //等号比较
        System.out.println(str==str1);
        //比较
        boolean b=str.equals(str1);
        System.out.println(b);
        //忽略大小写的比较
        boolean b1=str.equalsIgnoreCase(str1);
        System.out.println(b1);
    }
}
