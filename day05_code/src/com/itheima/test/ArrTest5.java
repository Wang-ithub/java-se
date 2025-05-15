package com.itheima.test;

import java.util.Random;

public class ArrTest5 {
    public static void main(String[] args) {
        /*生成10个1~100之间的随机数存入数组
        1.求出所有数据的和
        2.求所有数据的平均数
        3.统计有多少个数据比平均值小
         */
        /*学习到的： System.out.print print后面没有ln就不换行
        要换行就加ln
         */
        //生成随机数
        Random rand = new Random();
        //定义一个大小为10的数组
        int[] arr = new int[10];
        //遍历数组并将随机数塞入数组
        for (int i = 0; i < arr.length; i++) {
            arr[i] = rand.nextInt(100)+1;
            //输出观察下
            System.out.print(arr[i]+" ");
        }
        //求所有数据的和
        //定义一个求和变量
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        System.out.println("和为："+sum);
        //求所有数据的平均数
        //对上面求和得到的数据除个arr.length就好
        int pjs=sum/arr.length;
        System.out.println("平均数为："+pjs);
        //统计有多少个数据比平均值小
        //遍历数组
        //定义一个计数器
        int count=0;
        for (int i = 0; i < arr.length; i++) {
            //判断比较
            if(arr[i]<=pjs){
                count++;
            }
        }
        System.out.println("有"+count+"个数比平均数小");
    }
}
