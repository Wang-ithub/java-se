package com.itheima.test;

import java.util.Scanner;

public class Test7 {
    public static void main(String[] args) {
        //定义一个方法判断数组中某一个数是否存在，将结果返回给调用处
        //contains:是否包含
        //定义一个数组
        int[]arr = {1,2,3,4,5,6,7,8,9};
        //键盘录入一个数
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        //调用方法判断，存在返回true，否则返回false
        boolean array = contains(arr, number);
        //输出结果
        System.out.println(array);
    }
    //定义一个方法判断数组中某一个数是否存在
    public static boolean contains(int[] arr, int number) {
        //循环遍历
        for (int i = 0; i < arr.length; i++) {
            //对比判断
            if(arr[i] == number){
                return true;
            }
        }
        return false;
    }
}
