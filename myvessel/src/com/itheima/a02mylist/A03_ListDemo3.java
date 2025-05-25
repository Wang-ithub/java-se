package com.itheima.a02mylist;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class A03_ListDemo3 {
    public static void main(String[] args) {
        //List独有的遍历方式

        //创建集合并添加元素,list也是一个接口，研究它的方法需要创建实现类对象
        List<Integer> list=new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);

        //迭代器遍历
        Iterator<Integer> iterator = list.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
        System.out.println("---------------------------");

        //增强for遍历
        for (Integer i : list) {
            System.out.println(i);
        }
        System.out.println("---------------------------");

        //lambda表达式遍历
        list.forEach(integer-> System.out.println(integer));
        System.out.println("---------------------------");

        //普通for遍历
        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i));
        }
        System.out.println("---------------------------");

        //列表迭代器遍历(遍历时，可以添加元素）
        ListIterator<Integer> integerListIterator = list.listIterator();
        while (integerListIterator.hasNext()) {
            System.out.println(integerListIterator.next());
        }

    }
}
