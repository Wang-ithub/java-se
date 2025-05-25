package com.itheima.a03mygenerics;

public class Test4 {
    public static void main(String[] args) {
        //泛型接口（通过创建对象的时候去确定类型）

        MyArraysList3<Integer> list=new MyArraysList3();
        list.add(1);
        list.add(2);

        MyArraysList3<String> stringList=new MyArraysList3();
        stringList.add("1");
        stringList.add("2");
        stringList.add("3");
    }
}
