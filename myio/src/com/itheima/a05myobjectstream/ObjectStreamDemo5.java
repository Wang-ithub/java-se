package com.itheima.a05myobjectstream;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.ArrayList;

public class ObjectStreamDemo5 {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        //反序列化
        ObjectInputStream ois=new ObjectInputStream(new FileInputStream("myio\\stu.txt"));
        ArrayList<Student> list = (ArrayList<Student>) ois.readObject();
        ois.close();
        for (Student student : list) {
            System.out.println(student);
        }
    }
}
