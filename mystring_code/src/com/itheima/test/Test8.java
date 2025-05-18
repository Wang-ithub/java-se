package com.itheima.test;

import java.util.Scanner;

public class Test8 {
    public static void main(String[] args) {
        //敏感词替换

        //写一个敏感词库
        String[] badTalk={"nnd","cnm","tmd","sb"};
        //写一句话
        //String talk="你会不会玩游戏啊，cnm,tmd";

        //输入一句话
        Scanner sc=new Scanner(System.in);
        //提示一下
        System.out.println("请输入：");
        String talk=sc.next();

        //使用 str.replace(新词，旧词）进行替换
        //循环替换
        for (int i = 0; i < badTalk.length; i++) {
            talk = talk.replace(badTalk[i],"***");
        }
        System.out.println(talk);
    }
}
