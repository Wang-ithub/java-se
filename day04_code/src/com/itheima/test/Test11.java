package com.itheima.test;

public class Test11 {
    public static void main(String[] args) {
        //求1~100的偶数和
        //先定义一个变量用来存储这些和
        int sum=0;
        //循环遍历找到1~100的数字
        for(int i=0;i<=100;i++){
            //再对这些数字进行筛选
            if(i%2==0){
                sum+=i;
            }
        }
        System.out.println(sum);
    }
}
