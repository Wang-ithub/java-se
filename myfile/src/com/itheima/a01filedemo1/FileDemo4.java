package com.itheima.a01filedemo1;

import java.io.File;

public class FileDemo4 {
    public static void main(String[] args) {
        //遍历当前路径下的所有内容
        File f1=new File("D:\\Java\\bbb\\a.txt");
        File[] files = f1.listFiles();
        System.out.println(files);

//        for (File file : files) {
//            System.out.println(file);
//        }

    }
}
