package com.ithiema.test;

import java.util.ArrayList;
import java.util.Arrays;

public class Test2 {
    public static void main(String[] args) {
        //创建集合
        ArrayList<Student> list = new ArrayList<>();
        list.add(new Student("zhangsan",1));
        list.add(new Student("lisi",2));
        list.add(new Student("wangwu",3));

        //获取姓名放到数组当中
        String[] array = list.stream().map(new Test2()::getName1).toArray(String[]::new);
        String[] array2 = list.stream().map(Student::getName).toArray(String[]::new);
        System.out.println(Arrays.toString(array));
    }

    public String getName1(Student stu) {
        return stu.getName();
    }
}
