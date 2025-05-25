package com.itheima.a03mygenerics;

import java.util.Arrays;

public class MyArraysList<E> {
    //泛型类
    //简单写一下ArraysList的add方法
    Object[] obj=new Object[10];
    int size;

    //添加元素的方法
    public boolean add(E e){
        //添加元素
        obj[size]=e;
        //size++
        size++;
        return true;
    }

    //通过索引获取元素的方法
    public E get(int index){
        return (E)obj[index];
    }

    @Override
    public String toString() {
        return Arrays.toString(obj);
    }
}
