package com.itheima.a01mycollection;

import java.util.ArrayList;
import java.util.Collection;

public class A05_CollectionDemo5 {
    public static void main(String[] args) {
        //lambda表达式遍历集合（不熟悉先使用匿名内部类，再改成lambda表达式）

        //创建集合并添加元素
        Collection<String> coll=new ArrayList<>();
        coll.add("A");
        coll.add("B");
        coll.add("C");

        coll.forEach(s-> System.out.println(s));
    }
}
