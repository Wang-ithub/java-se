package com.itheima.test;

public class Test2 {
    public static void main(String[] args) {
        /*猴子吃桃*/
        System.out.println(getSum(1));
    }

    public static int getSum(int day) {
        //出口
        if(day == 10){
            return 1;
        }

        return getSum(day+1)*2+2;
    }
}
