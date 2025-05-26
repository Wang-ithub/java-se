package com.ithiema.test;

import java.util.ArrayList;
import java.util.Arrays;

public class Test3 {
    public static void main(String[] args) {
        //创建集合
        ArrayList<Student> list = new ArrayList<>();
        list.add(new Student("zhangsan",1));
        list.add(new Student("lisi",2));
        list.add(new Student("wangwu",3));

        String[] array = list.stream().map(new Test3()::m).toArray(String[]::new);
        System.out.println(Arrays.toString(array));

    }

    public String m(Student s) {
        return s.getName()+"-"+s.getAge();
    }
}
