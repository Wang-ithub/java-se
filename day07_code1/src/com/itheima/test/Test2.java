package com.itheima.test;

public class Test2 {
    public static void main(String[] args) {
        //判断101~200之间有多少个质数，并输出所有质数
        //遍历101~200
        //计数器
        int count=0;
        for (int i = 101; i <=200; i++) {
            //标记
            boolean flag=true;
            //把得到的数除以比他小的数，看是否能被整除
            for (int j = 2; j <= square(i); j++) {
                //判断
                if(i%j==0){
                    //不是质数
                    //标记一下
                    flag=false;
                    //不是质数，直接跳出这层循环就好了
                    break;
                }
            }
            //一个i判断完后就再看看是不是质数，是否输出
            if(flag){
                //是质数
                System.out.print(i+" ");
                count++;
            }
        }
        System.out.println();
        System.out.println("有"+count+"个质数");
    }
    //创建一个方法用来求i的平方根
    public static int square(int i){
        //循环找到平方根整数部分
        for(int j=1;j<=i;j++){
            //判断
            if(j*j<=i&&(j+1)*(j+1)>i){
                return j;
            }
        }
        return 0;
    }
}
