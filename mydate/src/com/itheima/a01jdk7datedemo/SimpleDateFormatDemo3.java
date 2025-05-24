package com.itheima.a01jdk7datedemo;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class SimpleDateFormatDemo3 {
    public static void main(String[] args) throws ParseException {
        /*秒杀活动2023-11-11 0:0:0到2023-11-11 0:10:0
        小明：2023-11-11 0:01:0
        小家：2023-11-11 0:11:0
        问他们有没有参加上活动
         */

        //记录活动时间
        String str1="2023-11-11 0:0:0";
        String str2="2023-11-11 0:10:0";

        //记录小米和小佳参与的时间
        String str3="2023-11-11 0:0:01";
        String str4="2023-11-11 0:10:01";

        //把他们的时间都转为毫秒进行比较
        //先解析字符串
        SimpleDateFormat sdf1=new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

        Date d1 = sdf1.parse(str1);
        Date d2 = sdf1.parse(str2);
        Date d3= sdf1.parse(str3);
        Date d4 = sdf1.parse(str4);
        //用date调用方法
        long t1 = d1.getTime();
        long t2 = d2.getTime();
        long t3 = d3.getTime();
        long t4 = d4.getTime();
        //判断
        if(t3>=t1&&t3<=t2){
            System.out.println("小明参与上了活动");
        } else {
            System.out.println("小明没参与上");
        }

        if(t4>=t1&&t4<=t2){
            System.out.println("小佳参与上了活动");
        }else {
            System.out.println("小佳没参与上");
        }
    }
}
