package com.itheima.a01jdk7datedemo;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class SimpleDateFormatDemo2 {
    public static void main(String[] args) throws ParseException {
        /*将字符串"2000-11-11"转换为2000年11月11号*/

        //定义字符串
        String str="2000-11-11";
        //将字符串解析为date对象，此时要保证括号内定义的和字符串的格式一样
        SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd");
        Date date = sdf.parse(str);
        //将对象格式化为字符串输出
        SimpleDateFormat sdf1=new SimpleDateFormat("yyyy年MM月dd日");
        String format = sdf1.format(date);
        System.out.println(format);
    }
}
