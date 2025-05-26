package com.itheima.a01filedemo1;

import java.io.File;
import java.io.IOException;

public class FileDemo3 {
    public static void main(String[] args) throws IOException {
        //创建file对象
        File f1 = new File("D:\\Java\\aaa");

        //1.创建一个新的空的文件
        boolean b = f1.createNewFile();
        System.out.println(b);

        //2.创建单级文件夹
//        boolean mkdir = f1.mkdir();
//        System.out.println(mkdir);

        //3.创建多级文件夹（也可以创建单级文件夹）
//        boolean mkdirs = f1.mkdirs();
//        System.out.println(mkdirs);

        //4.删除文件/空文件夹
//        boolean delete = f1.delete();
//        System.out.println(delete);

    }
}
