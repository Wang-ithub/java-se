package com.itheima.test;

public class Test7 {
    public static void main(String[] args) {
        /*汽车无人驾驶
        汽车行驶遇到红路灯就会进行判断
        红灯亮 停止
        黄灯亮 减速
        绿灯亮 行驶
         */
        //同时存在3个灯，每个灯只有两种状态，可以使用布尔类型变量表示3个灯的状态
        boolean isLightGreen = true;
        boolean isLightRed = false;
        boolean isLightYellow = false;
        //判断
        if(isLightGreen){
            System.out.println("行驶");
        }else if(isLightRed){
            System.out.println("停止");
        }else if(isLightYellow){
            System.out.println("减速");
        }
    }
}
