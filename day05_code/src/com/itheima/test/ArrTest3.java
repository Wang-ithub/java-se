package com.itheima.test;

public class ArrTest3 {
    public static void main(String[] args) {
        /*定义一个数组存储1~10,遍历得到每一个元素
        如果是奇数，则将当前数字扩大两倍
        如果是偶数，则将当前数字变为二分之一
         */
        //定义一个数组存储1~10
        int[] arr = {1,2,3,4,5,6,7,8,9,10};
        //遍历
        for (int i = 0; i < arr.length; i++) {
            //判断奇偶数
            if(arr[i] % 2 == 0) {
                arr[i]/=2;
            } else {
                arr[i]*=2;
            }
            //循环一次打印一次刚刚好//
            // md 被教育了，一个循环最好只干一件事情，否则后面学得深入之后一个循环干很多事情会容易搞混乱
            //System.out.println(arr[i]);
        }
        //老老实实再写一个循环来打印
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }
}
