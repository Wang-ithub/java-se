package com.itheima.test;

import java.util.Random;

public class Test5 {
    public static void main(String[] args) {
        /*需求：在歌唱比赛中，有六名评委给选手打分，分数范围是[0~100]之间的整数。
        选手的最后得分为：去掉最高分，最低分后的4个评委的平均分，
        请完成上述过程并计算出选手的得分
         */
        //分析
        //1.随机6个分数来模拟评委的打分
        Random rand = new Random();
        //定义数组
        int[] arr = new int[6];
        for(int i = 0; i < 6; i++) {
            int r = rand.nextInt(101);
            System.out.print(r+" ");
            //把随机到的6个分数存入数组
            arr[i] = r;
        }
        System.out.println();
        //2.去掉最高分和最低分
        //找到最高分
        //定义变量存max
        int max=arr[0];
        for(int i = 0; i < 6; i++) {
            //判断
            if(arr[i]>max) {
                max = arr[i];
            }
        }
        //找到最高分了
        System.out.println("max:"+max);
        //找最低分
        int min=arr[0];
        for(int i = 1; i < 6; i++) {
            if(arr[i]<min) {
                min = arr[i];
            }
        }
        //找到最低分了
        System.out.println("min:"+min);
        //循环求和
        //定义求和变量
        int sum = 0;
        for(int i = 0; i < 6; i++) {
            //判断，最高分和最低分不能加进去
            if(arr[i]!=min&&arr[i]!=max) {
                sum += arr[i];
            }
        }
        System.out.println("平均值:"+sum/(arr.length-2));
    }
}
