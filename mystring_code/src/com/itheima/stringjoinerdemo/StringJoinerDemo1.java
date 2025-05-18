package com.itheima.stringjoinerdemo;

import java.util.StringJoiner;

public class StringJoinerDemo1 {
    public static void main(String[] args) {
        //熟悉一下StringJoiner
        //这是一个用来高效拼接字符串的操作，可以指定间隔，开始和结束符号
        //和StringBuilder一样都可以看成是一个容器，里面字符串的内容可以被改变
        //要注意的是这个类里面没有空参构造
        //这个类目前只能用来添加字符串

        //创建对象
        StringJoiner sj=new StringJoiner(", ","[","]");

        //添加字符串,这个类目前只能用来添加字符串
        String str = sj.add("aaa").add("bbb").add("ccc").toString();
        System.out.println(str);

        //获取字符串长度,包括了整个数据的长度
        int len = sj.length();
        System.out.println(len);
    }
}
