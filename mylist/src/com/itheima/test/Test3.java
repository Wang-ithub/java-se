package com.itheima.test;

import java.util.ArrayList;
import java.util.Scanner;

public class Test3 {
    public static void main(String[] args) {
        /*定义一些集合，添加一些学生对象，遍历学生信息
        要求：学生数据来自键盘录入*/

        ArrayList<Student> list = new ArrayList<>();

        Scanner sc = new Scanner(System.in);

        //添加学生对象
        for (int i = 0; i < 3; i++) {
            Student s1 = new Student();
            System.out.println("请输入学生姓名：");
            s1.setName(sc.next());
            System.out.println("请输入学生年龄：");
            s1.setAge(sc.nextInt());
            list.add(s1);
        }


        //遍历
        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i).getName()+","+list.get(i).getAge());
        }
    }
}
