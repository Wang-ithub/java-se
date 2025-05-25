package com.itheima.a01mycollection;

import java.util.ArrayList;
import java.util.Collection;

public class A04_CollectionDemo4 {
    public static void main(String[] args) {
        //增强for遍历集合，底层其实还是一个迭代器，但使用起来方便

        //创建集合并添加元素
        Collection<String> coll=new ArrayList<>();
        coll.add("A");
        coll.add("B");
        coll.add("C");

        //集合名.for快捷生成
        for (String str : coll) {
            //修改str不改变集合内的元素，这里str只是一个单纯的变量用来记录集合内当前被遍历的元素
            str="aaa";

        }
        System.out.println(coll);
    }
}
