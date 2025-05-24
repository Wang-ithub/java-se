package com.itheima.test;

public class Test1 {
    public static void main(String[] args) {
        /*不死神兔，斐波那契数列*/


        int[] arr=new int[12];
        arr[0]=1;
        arr[1]=1;

        //方法1：用数组写
//        for (int i = 2; i < arr.length; i++) {
//            arr[i]=arr[i-2]+arr[i-1];
//        }
//        System.out.println(arr[arr.length-1]);


        //方法2：用递归写
        int num = getNum(12);
        System.out.println(num);
    }

    public static int getNum(int month) {
        //出口
        if(month ==1|| month ==2){
            return 1;
        }

        return getNum(month-1)+getNum(month-2);
    }
}
