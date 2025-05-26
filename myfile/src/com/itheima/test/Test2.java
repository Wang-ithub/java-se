package com.itheima.test;

import java.io.File;

public class Test2 {
    public static void main(String[] args) {
        //定义一个方法找某一个文件夹中，是否有以avi结尾的电影（暂时不需要考虑子文件夹）

        //创建对象并指定路径
        File f1=new File("D:\\Java\\ccc");

        System.out.println(haveAvi(f1));

    }

    public static boolean haveAvi(File f) {
        //遍历寻找
        File[] files = f.listFiles();
        for (File file : files) {
            if(file.getName().endsWith("xls")){
                return true;
            }
        }
        return false;
    }
}
