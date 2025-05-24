package com.itheima.test;

public class Test3 {
    public static void main(String[] args) {

        System.out.println(getSum(20));
    }

    public static int getSum(int n) {

        //出口
        if(n==1){
            return 1;
        } else if (n==2) {
            return 2;
        }else if(n==3){
            return 4;
        }


        //规律
        return getSum(n-1)+getSum(n-2)+getSum(n-3);

    }
}
