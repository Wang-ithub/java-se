package com.itheima.a01jdk7datedemo;

import java.util.Date;
import java.util.Random;

public class DateDemo1 {
    public static void main(String[] args) {
        //打印时间原点开始一年之后的时间

        //创建date时间的对象
        Date d1 = new Date();
        //获取1年对应的毫秒值
        long time=1000*60*60*24*365L;
        //存入对象
        d1.setTime(time);
        //打印
        System.out.println();


        //定义任意两个Date对象，比较一下哪个时间在前，哪个在后

        //随机生成时间
        Random r=new Random();
        //创建两个时间对象
        Date d2 = new Date(Math.abs(r.nextInt()));
        Date d3 = new Date(Math.abs(r.nextInt()));
        //比较
        if(d2.getTime()>d3.getTime()){
            System.out.println("d1在后");
        }else if(d3.getTime()>d2.getTime()){
            System.out.println("d1在前");
        }else{
            System.out.println("一样");
        }
    }
}
