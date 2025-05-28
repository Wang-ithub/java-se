package com.itheima.test;

import java.util.Random;

public class Test1 {
    public static void main(String[] args) {
        //int[] tempArr={0,1,2,3,4,5,6,7,8,9,10,11,12,13,14,15};
        //要求：打乱一维数组中的数据，并按照4个一组的方式添加到二维数组中

        //定义一个数组
        int[] tempArr={0,1,2,3,4,5,6,7,8,9,10,11,12,13,14,15};
        //生成随机索引
        Random r=new Random();
        //循环拿到数组每一个数字，并与随机索引对应的数字进行交换
        for (int i = 0; i < tempArr.length; i++) {
            //随机索引
            int index=r.nextInt(tempArr.length);
            //交换
            int temp=tempArr[i];
            tempArr[i]=tempArr[index];
            tempArr[index]=temp;
        }
        //打乱完成
        for (int i = 0; i < tempArr.length; i++) {
            System.out.print(tempArr[i]+" ");
        }
        System.out.println();

        //定义一个二维数组
        int[][] arr=new int[4][4];
        //按照4个一组的方式添加到二维数组中
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                arr[i][j]=tempArr[i*4+j];
            }
        }

        //输出看下
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.print(arr[i][j]+" ");
            }
        }


    }
}
