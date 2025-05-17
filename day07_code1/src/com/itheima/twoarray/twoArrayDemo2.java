package com.itheima.twoarray;

public class twoArrayDemo2 {
    public static void main(String[] args) {
        /*某商场每个季度营业额如下
        第一季度：22,66,44
        第二季度：77,33,88
        第三季度：25,45,65
        第四季度：11,66,99
        要求计算出每个季度的总营业额和全年的总营业额
         */
        //分析
        //将数据按季度存入二维数组
        int[][] arrt = {
                {22, 66, 44},
                {77, 33, 88},
                {25, 45, 65},
                {11, 66, 99}
        };
        //定义求和变量
        int yearSum = 0;
        for (int i = 0; i < arrt.length; i++) {
            //定义求和变量
            int monthSum = 0;
            for (int j = 0; j < arrt[i].length; j++) {
                monthSum += arrt[i][j];
            }
            System.out.println("第"+(i+1)+"季度营业额为"+monthSum+"w");
            //同时计算年营业额
            yearSum += monthSum;
        }
        System.out.println("全年总营业额为"+yearSum+"w");
    }
}
