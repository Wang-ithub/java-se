package com.itheima.test;

import java.util.Random;
import java.util.Scanner;

public class Test4 {
    public static void main(String[] args) {
        /*生成一个1~100的随机数，实用程序实现猜数字游戏*/
        /*拓展需求：3次猜不中，直接提示猜中了*/
        //思路：生成随机数，叫玩家输入数字，进行判断猜大了或者猜小了
        /*注意点：生成随机数的代码int number = r.nextInt(100) + 1;不能写在循环里面，
        否则每一次循环都会继续生成随机数*/
        //生成1~100随机数
        Random r = new Random();
        int number = r.nextInt(100) + 1;
        //这边输出一下随机生成的数字，方便测试代码
        System.out.println(number);
        //键盘录入玩家猜的数字
        Scanner sc = new Scanner(System.in);
        //定义一个计数器
        int count=0;
        while(true){
            System.out.println("键盘输入猜的数字（范围1~100）");
            int guessNumber = sc.nextInt();
            //猜一次，count加一
            count++;
            //判断当次数达到3次还没猜中时，直接输出猜中了
            if(count==3){
                System.out.println("猜中了");
                //下面不用进行了，直接跳出
                break;
            }
            //判断
            if (number == guessNumber) {
                System.out.println("猜对了");
                break;
            } else if (number > guessNumber) {
                System.out.println("猜小了");
            } else if (number< guessNumber) {
                System.out.println("猜大了");
            }
        }
    }
}
