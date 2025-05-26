package com.itheima.test;

import java.io.File;

public class Test5 {
    public static void main(String[] args) {
        //删除多级文件夹

        File f1 = new File("D:\\a");
//        boolean mkdirs = f1.mkdirs();
//        System.out.println(mkdirs);

        delete(f1);

    }

    public static void delete(File f1) {
        File[] files = f1.listFiles();
        for (File f : files) {
            //拿到里面每一个文件再进行判断
            if (f.isDirectory()) {
                //还是文件夹，继续递归
                delete(f);
            } else {
                //不是文件夹，直接删除就好
                f.delete();
            }
        }
        //空文件夹，直接删除
        f1.delete();
    }
}
