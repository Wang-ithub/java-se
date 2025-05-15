package com.itheima.test;

public class ArrTest4 {
    public static void main(String[] args) {
        /*定义数组求最大值33 5 22 44 55*/
        //定义数组
        int[] arr = {33,5,22,44,55};
        //先认为arr[0]最大
        int max=arr[0];
        //遍历,已经认为arr[0]最大了，所以直接从arr[1]开始给她比较就好了
        for (int i = 1; i < arr.length; i++) {
            //判断大小
            if(arr[i] >=max){
                max=arr[i];
            }
        }
        System.out.println(max);
    }
}
