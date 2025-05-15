package com.itheima.test;

import java.util.Random;

public class Test7 {
    public static void main(String[] args) {
        /*一个大v直播抽奖，奖品是现金红包，分别有{2，588，888，1000，10000}五个奖金。
        请使用代码模拟抽奖，打印出每个奖项，奖项的出现顺序要随机且不重复。
        每个奖项单独打印一行
         */
        /*优化代码思路：可以把奖池打乱再顺序输出*/
        //分析
        //定义一个数组用来存放这些奖项
        int[] arr ={2,588,888,1000,10000};
        //定义一个数组用来存放随机索引
        int[] rArr = new int[arr.length];
        //获取随机索引并输出
        Random rand = new Random();
        for(int i=0; i<arr.length; i++){
            //标记一下
            boolean flag = false;
            //获取随机索引
            int r=rand.nextInt(arr.length);
            //把获取到的随机索引存入数组
            rArr[i]=r;
            //查看已经随机出的索引，不能重复，如果重复，则不打印并重新随机
            for(int j=0; j<i; j++){
                //判断
                if(r==rArr[j]){
                    //标记一下,存在重复
                    flag=true;
                }
            }
            //判断是否打印
            if(flag){
                //不打印
                i--;
            }else {
                //打印
                System.out.println(arr[r]+"的奖金被抽出");
            }
        }
    }
}
