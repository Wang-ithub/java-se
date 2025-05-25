package com.itheima.a03mygenerics;

import java.util.ArrayList;

public class ListUtil {

    private ListUtil(){}

    //用来添加多个集合的元素
    public static<E> void addAll(ArrayList<E> list, E e, E e1, E e2){
        list.add(e);
        list.add(e1);
        list.add(e2);
    }

    public static<E> void addAll1(ArrayList<E> list, E...e){
        for (E e1 : e) {
            list.add(e1);
        }
    }
}
