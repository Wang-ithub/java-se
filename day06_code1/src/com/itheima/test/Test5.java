package com.itheima.test;

public class Test5 {
    public static void main(String[] args) {
        /*定义一个方法用于数组遍历，要求遍历的结果是在一行上
        例如：[11,22,33,44,55]
         */
        //定义一个数组
        int[] arr = {1,2,3,4,5};
        //调用方法
        printArr(arr);
    }
    //创建方法
    public static void printArr(int[] arr) {
        //循环遍历
        //循环前先加一个[
        System.out.print("[");
        for (int i = 0; i < arr.length-1; i++) {
            //去掉ln不换行输出
            System.out.print(arr[i]+",");
        }
        //最后一个单独打印，不要，
        System.out.print(arr[arr.length-1]);
        //循环结束后再加一个]
        System.out.println("]");
    }
}
