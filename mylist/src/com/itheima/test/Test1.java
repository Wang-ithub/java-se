package com.itheima.test;

import java.util.ArrayList;

public class Test1 {
    public static void main(String[] args) {
        /*定义一个集合，添加字符串，并遍历
        按[aaa,bbb,ccc,ddd]的格式遍历
         */

        //创建集合对象
        ArrayList<String> list = new ArrayList<>();

        //添加
        list.add("a");
        list.add("b");
        list.add("c");

        //遍历
        System.out.print("[");
        for (int i = 0; i < list.size(); i++) {
            if (i == list.size() - 1) {
                System.out.println(list.get(i) + "]");
                break;
            }
            System.out.print(list.get(i) + ",");
        }
    }
}
