package com.itheima.a02mylist;

import java.util.ArrayList;
import java.util.List;

public class A01_ListDemo1 {
    public static void main(String[] args) {
        //list里面独有的方法

        //创建集合并添加元素,list也是一个接口，研究它的方法需要创建实现类对象
        List<String> list=new ArrayList<>();
        list.add("A");
        list.add("B");
        list.add("C");

        //在集合中指定位置插入元素,插入后其他元素会往后移
        list.add(1,"dd");
        System.out.println(list);

        //删除元素
        list.remove(2);
        System.out.println(list);

        //修改
        list.set(1, "aaa");
        System.out.println(list);

        //返回指定索引元素
        String string = list.get(1);
        System.out.println(string);

    }
}
