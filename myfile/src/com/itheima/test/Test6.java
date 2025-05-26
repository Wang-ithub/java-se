package com.itheima.test;

import java.io.File;

public class Test6 {
    public static void main(String[] args) {
        //统计文件夹总大小
        File f=new File("D:\\a");

        long len = getLen(f);
        System.out.println(len);
    }

    public static long getLen(File f) {
        int len = 0;
        File[] files = f.listFiles();
        for (File file : files) {
            if(file.isFile()) {
                len += file.length();
            }else {
                len += getLen(file);
            }
        }
        return len;
    }
}
