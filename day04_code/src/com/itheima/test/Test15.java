package com.itheima.test;

public class Test15 {
    public static void main(String[] args) {
        /*给两个int型正整数，被除数和除数
        将两数相除，要求不使用乘法，除法和%
        得到商和余数
         */
        //思路：用大的减小的，减了几次商就是几，减不了了留下来的就是余数

        //给两个数
        int chushu=35;
        int beichushu =3;
//        //判断大小
//        int max=a>b?a:b;
        //定义一个变量用来记录作减的次数，即商
        int count=0;
        //在循环里面减
        while(beichushu >=chushu){
            //开始作减
            beichushu -=chushu;
            //减一次加一次，最后得到的结果就是商
            count++;
        }
        System.out.println("商"+count);
        System.out.println("余数"+ beichushu);
    }
}
