package com.itheima.a04test;

import java.util.ArrayList;
import java.util.Scanner;

public class Test1 {
    public static void main(String[] args) {
        /*键盘录入一些1~100之间的整数，并添加到集合中
        直到集合之中所有数据之和超过200为止
         */

        //创建一个集合
        ArrayList<Integer> list = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        //循环键盘录入
        while(true){
            //键盘录入
            System.out.println("请输入1~100之间的数字");
            String str = sc.nextLine();
            int num=Integer.parseInt(str);
            //添加到集合
            list.add(num);
            //过滤违法数据
            if(num<1||num>100){
                //说明不符合要求
                System.out.println("输入数据违法");
                continue;
            }
            //到这里都是合法数据
            //求和
            int sum = getSum(list);
            //判断
            if(sum>=200){
                System.out.println("满足要求");
                break;
            }
        }

    }

    private static int getSum(ArrayList<Integer> list) {
        //循环获取集合数据求和
        int sum = 0;
        for (int i = 0; i < list.size(); i++) {
            sum += list.get(i);
        }
        return sum;
    }
}
