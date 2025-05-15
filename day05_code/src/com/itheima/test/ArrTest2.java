package com.itheima.test;

public class ArrTest2 {
    public static void main(String[] args) {
        /*定义一个数组存储1~10
        遍历得到每一个元素，统计数组里面一共有多少个能被3整除的数字
         */
        //定义一个数组存储1~10
        int[] arr ={1,2,3,4,5,6,7,8,9,10};
        //定义一个计数器用来统计
        int count=0;
        //遍历数组
        for (int i = 0; i < arr.length; i++) {
            //判断是否为能被3整除的数字
            if(arr[i] %3==0){
                //打印出来好检验代码
                //System.out.println(arr[i]);
                //有一个加一个
                count++;
            }
        }
        System.out.println(count);
    }
}
