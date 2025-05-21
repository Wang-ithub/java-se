package com.itheima.a01staticdemo1;

public class StudentTest {
    public static void main(String[] args) {
        Student.school = "北京大学";
        Student stu = new Student();
        stu.setName("zhangsan");
        stu.setAge(22);
        stu.show();
        Student stu2 = new Student();
        stu2.setName("lisi");
        stu2.setAge(23);
        stu2.show();

        int add = Math.add(1, 2);
        System.out.println(add);

    }
}
