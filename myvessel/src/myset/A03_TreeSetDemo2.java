package myset;

import java.util.TreeSet;

public class A03_TreeSetDemo2 {
    public static void main(String[] args) {
        //创建TreeSet集合，并添加学生对象
        TreeSet<Student1> ts = new TreeSet<>();
        ts.add(new Student1("zhangsan", 20));
        ts.add(new Student1("lisi", 23));
        ts.add(new Student1("wangwu", 13));

        //按照年龄排序，同年龄按姓名首字母排序，都相同认为是同一个人
        System.out.println(ts);
    }
}
