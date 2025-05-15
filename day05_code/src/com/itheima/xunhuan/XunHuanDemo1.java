package com.itheima.xunhuan;

public class XunHuanDemo1 {
    public static void main(String[] args) {
        //小老虎吃包子，第三个包子有虫子，跳过
        //思路：循环内加判断
        for (int i = 1; i <=5; i++) {
            System.out.println("吃包子");
            if(i==3){
                System.out.println("有虫子，跳过");
                //不能用break（跳出整个循环），要用continue（跳过本次循环）
                continue;
            }
        }
    }
}
