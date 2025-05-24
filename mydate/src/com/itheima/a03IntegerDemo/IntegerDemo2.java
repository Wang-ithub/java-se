package com.itheima.a03IntegerDemo;

public class IntegerDemo2 {
    public static void main(String[] args) {
        //把整数转成二进制
        Integer i1=100;
        String str1 = Integer.toBinaryString(i1);
        System.out.println(str1);
        //转成八进制
        String str2 = Integer.toOctalString(i1);
        System.out.println(str2);
        //转成十六进制
        String str3 = Integer.toHexString(i1);
        System.out.println(str3);

        //将字符串类型的整数转成int类型的整数
        String str4 = "100";
        int i = Integer.parseInt(str4);
        System.out.println(i);
        //将字符串类型的整数转成double类型的整数
        double v = Double.parseDouble(str4);
        System.out.println(v);

    }
}
