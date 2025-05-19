package com.itheima.test;

import java.util.ArrayList;

public class Test5 {
    public static void main(String[] args) {
        ArrayList<User> list = new ArrayList<>();

        User u1 = new User("zhangsan", 18);
        User u2 = new User("lisi", 18);
        User u3 = new User("wangwu", 18);

        list.add(u1);
        list.add(u2);
        list.add(u3);

        Boolean contains = contains(list, "wangwu");

        System.out.println(contains);;

    }

    //定义一个方法，根据对应的name查到对应的用户对象,存在返回true，不存在返回false
    public static Boolean contains(ArrayList<User> list, String name) {
        int i = indexOf(list, name);
        if(i>=0){
            return true;
        }
        return false;
    }

    //定义一个方法，根据对应的name查到对应的用户对象,存在返回对应索引，不存在返回-1
    public static int indexOf(ArrayList<User> list, String name) {
        for (int i = 0; i < list.size(); i++) {
            Boolean faly=list.get(i).getName().equals(name);
            if(faly){
                return i;
            }
        }
        return -1;
    }
}
