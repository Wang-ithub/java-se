package com.itheima.test;

import java.util.ArrayList;

public class Test2 {
    public static void main(String[] args) {
        /*泛型为基本数据类型时，不能传入基本数据类型
        可以传入基本数据类型的包装类
        除int和char外，其他类型的泛型都是首字母的大写
         */
        ArrayList<Integer> list = new ArrayList<>();
        ArrayList<Character> list1=new ArrayList<>();

        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);

        list1.add('a');
        list1.add('b');
        list1.add('c');

        System.out.println(list);
        System.out.println(list1);
    }
}
