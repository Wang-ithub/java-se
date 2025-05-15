package com.itheima.test;

public class ArrTest1 {
    public static void main(String[] args) {
        /*定义一个数组，里面存1，2，3，4，5
        遍历数组得到每一个元素，求数组里面所有数据和
         */
        //定义一个数组，里面存1，2，3，4，5
        int[] arr={1,2,3,4,5};
        //定义一个变量用来求和
        int sum=0;
        //arr.fori遍历得到每一个元素,并求和
        for (int i = 0; i < arr.length; i++) {
            sum+=arr[i];
        }
        System.out.println(sum);
    }
}
