package com.itheima.test;

import java.io.File;

public class Test4 {
    public static void main(String[] args) {
        //找到所有盘符里面所有以.txt结尾的文件

        //创建对象并指定路径
        getTxt();
    }

    public static void getTxt() {
        File[] files = File.listRoots();
        for (File file : files) {
            getTxt(file);
        }
    }

    public static void getTxt(File f) {
        //出口
        if(f.isFile()){
            //是文件，直接结束
            return;
        }

        //递归体
        //是文件夹，遍历寻找，找到直接输出其路径
        File[] files = f.listFiles();

        if(files!=null){
            for(File file : files) {
                if(file.isDirectory()) {
                    //还是文件夹
                    getTxt(file);
                }
                if(file.getName().endsWith(".txt")){
                    //找到了txt结尾的文件，直接输出路径
                    System.out.println(file.getAbsoluteFile());
                }
            }
        }
    }

}
