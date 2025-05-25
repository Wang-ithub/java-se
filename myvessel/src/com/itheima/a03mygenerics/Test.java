package com.itheima.a03mygenerics;

public class Test {
    public static void main(String[] args) {
        //测试泛型类

        //创建集合对象并添加元素
        MyArraysList<String> myList=new MyArraysList<>();
        myList.add("a");
        myList.add("b");
        myList.add("c");
        //输出
        System.out.println(myList.get(0));

        MyArraysList<Integer> myList1 =new MyArraysList<>();
        myList1.add(1);
        myList1.add(2);
        myList1.add(3);
        //输出
        System.out.println(myList1.get(1));

        System.out.println(myList);
    }
}
