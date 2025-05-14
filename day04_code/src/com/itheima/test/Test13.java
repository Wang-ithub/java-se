package com.itheima.test;

public class Test13 {
    public static void main(String[] args) {
        /*珠穆朗玛峰8844430毫米
        假如我有一张足够大的纸，厚度是0.1毫米
        请问折几次可以折成珠穆朗玛峰的高度
         */
        //定义两个变量分别用来表示珠穆朗玛峰高度和的厚度
        double height = 8844430;
        double paper = 0.1;
        //定义一个计数器
        int count = 0;
        //循环折纸
        while (paper <= height) {
            //折叠纸张
            paper *= 2;
            //记录折纸次数
            count++;
        }
        System.out.println(count);
    }
}
