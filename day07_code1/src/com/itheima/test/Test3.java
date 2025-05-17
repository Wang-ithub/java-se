package com.itheima.test;

import java.util.Random;

public class Test3 {
    public static void main(String[] args) {
        /*定义方法实现随机产生一个5位的验证码
        验证码格式
        1.长度为5
        2.前4位是大写字母或小写字母
        3.最后一位是数字
         */
        /*小方法：如果以后需要在一堆没有什么规律的数据中抽取
        可以想把这些数据放到数组当中
        再随机抽取索引
         */
        //分析
        //1.先产生随机数
        Random rand = new Random();
        //要生成随机大小写，就要先得到a~z和A~Z对应的ASCII码表的值
        //其中A~Z是65~90，a~z是97~122
        //定义一个数组用来存储折随机出来的5个值
        int[] arr = new int[5];
        //先随机前面四个
        for(int i=0;i<4;i++){
            //随机看下是要大写还是小写
            int r4 = rand.nextInt(2);
            //判断这一个位置随机到小写还是大写
            if(r4==0){
                //大写字母
                int r1 = rand.nextInt(26)+65;//65~90-->0~25-->+65
                //抽到大写,把随机到的大写对应值填入数组
                arr[i]=r1;
            }else if(r4==1){
                //小写字母
                int r2 = rand.nextInt(26)+97;
                //抽到小写,把随机到的小写对应值填入数组
                arr[i]=r2;
            }
        }
        //数字0~9就行
        int r3 = rand.nextInt(10);
        //把最后一个随机数字填进去
        arr[4]=r3;

        //全部填好了，打印看下
        //1~4个位置是要按照字符类型打印
        for(int i=0;i<arr.length-1;i++){
            System.out.print((char)arr[i]);
        }
        //打印最后一个位置
        System.out.println(arr[arr.length-1]);
    }
}
