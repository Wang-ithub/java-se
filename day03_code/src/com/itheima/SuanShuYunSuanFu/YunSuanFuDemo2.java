package com.itheima.SuanShuYunSuanFu;

public class YunSuanFuDemo2 {
    public static void main(String[] args) {
        //（字符）字符串“+”操作
        System.out.println("a"+1);//a1  字符串+任何数据=字符串 连接作用
        System.out.println(1+'a');//98  字符+任何数据=整数 字符按照编码表对应数字相加
        System.out.println(1+2+"a"+1+2);//3a12  字符串+任何数据=字符串 连接作用 从左往右依次计算
    }
}
