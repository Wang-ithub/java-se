package com.itheima.test;

import java.io.File;
import java.io.IOException;

public class Test1 {
    public static void main(String[] args) throws IOException {
        //在当前模块下的aaa文件夹中创建一个a.txt文件

        //创建file对象并指定路径
        File f1=new File("myfile\\aaa");
        //创建文件夹
        System.out.println(f1.mkdirs());
        //在文件夹里面创建文件 拼接一下
        File f2=new File(f1,"a.txt");
        boolean b = f2.createNewFile();
        System.out.println(b);
    }
}
