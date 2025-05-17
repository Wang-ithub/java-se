package com.itheima.test;

public class Test4 {
    public static void main(String[] args) {
        /*使用方法重构的思想，设计比较两个整数是否相同的方法
        要求：兼容全整数类型（byte，short，int，long）
         */
        //这边调用
        test((byte)2,(byte)2);
        test(2,3);

    }
    //感觉只要一个两个形参都是long类型的方法就够了
    public static void test(long a, long b) {
        //比较是否相同
        if(a == b){
            System.out.println("相同");
        }else {
            System.out.println("不相同");
        }
    }
}
