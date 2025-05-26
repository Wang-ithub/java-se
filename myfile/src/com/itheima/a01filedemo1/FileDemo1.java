package com.itheima.a01filedemo1;

import java.io.File;

public class FileDemo1 {
    public static void main(String[] args) {
        //熟悉一下File的构造方法

        //字符串表示的路径
        String pathName ="D:\\Java\\Java1\\FileDemo1.java";
        String child=".txt";

        //1.将字符串表示的路径变成file对象（方便后面调用file方法）
        File f1 = new File(pathName);
        System.out.println(f1);

        //2.把父级路径和子级路径进行拼接
        File f2 = new File(pathName,child);
        System.out.println(f2);

        //3.把父级路径和子级路径进行拼接
        File f3 = new File(f1,child);
        System.out.println(f3);
    }
}
