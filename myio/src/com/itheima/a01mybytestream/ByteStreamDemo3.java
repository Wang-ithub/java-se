package com.itheima.a01mybytestream;

import java.io.UnsupportedEncodingException;

public class ByteStreamDemo3 {
    public static void main(String[] args) throws UnsupportedEncodingException {
        //熟悉一下编码解码时的一些错误导致的乱码异常

        //定义一个用于实验编码解码的数据
        String str="ai你哦";

        //编码：把数据按照指定编码规范转成对应二进制信息
        //（其中GBK是2个字节为一个中文，UTF-8是3个）
        //并以字节的大小存入数组
        byte[] bytes = str.getBytes();
        //解码：把编码后得到的字节数组按照指定编码规范解码
        String s = new String(bytes);
        System.out.println(s);
    }
}
