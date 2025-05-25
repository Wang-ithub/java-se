package com.itheima.a01mycollection;

import java.util.ArrayList;
import java.util.Collection;

public class A01_CollectionDemo1 {
    public static void main(String[] args) {
        //单列集合顶层接口collection

        //collection是一个接口，不能直接创建对象，
        //但现在要学习它，可以利用多态创建其实现类的对象
        Collection<String> coll=new ArrayList<>();

        //添加
        coll.add("A");
        coll.add("B");
        coll.add("C");
        System.out.println(coll);

        //清空
//        coll.clear();
//        System.out.println(coll);

        //删除
        coll.remove("A");
        System.out.println(coll);

        //判断是否包含
        System.out.println(coll.contains("B"));

        //判断是否为空
        System.out.println(coll.isEmpty());

        //集合长度
        System.out.println(coll.size());
    }
}
