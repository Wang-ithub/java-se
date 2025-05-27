package com.itheima.mytest;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;

public class Test1 {
    public static void main(String[] args) throws FileNotFoundException {
        //创建要拷贝文件夹的file对象
//        File f1 = new File("D:\\a","c");
        //File f2 = new File("D:\\c");

        FileOutputStream fos = new FileOutputStream(new File("D:\\a","c.txt"));
    }
}
