package com.itheima.test;

public class Test6 {
    public static void main(String[] args) {
        //设计一个方法，求数组的最大值，并将最大值返回
        //先定义一个数组
        int[] arr = {1, 2, 3, 4, 5};
        //调用方法并用变量接收
        //这里有快捷键，光标停在方法名上，ctrl+alt+v自动生成左边
        int max = getMax(arr);
        //输出max
        System.out.println(max);
    }

    //定义方法求数组最大值
    public static int getMax(int[] arr) {
        //循环遍历找到最大值
        //定义一个max，先认为arr[0]最大
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            //判断最大值
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        //返回max
        return max;
    }
}
