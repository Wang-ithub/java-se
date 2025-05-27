package com.itheima.test;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class Test1 {
    public static void main(String[] args) throws IOException {
        //拷贝一个文件夹，考虑子文件夹
        //拷贝文件夹用字节流

        //创建要拷贝文件夹的file对象
        File f1 = new File("D:\\a");
        File f2 = new File("D:\\b");

        copy(f1,f2);
    }

    public static void copy(File f1,File f2) throws IOException {
        //不管有没有，先创建一个f2表示的文件夹
        f2.mkdirs();
        //进入文件夹f1
        File[] files = f1.listFiles();
        //遍历f1里面的信息
        for (File file : files) {
            //判断
            if (file.isFile()) {
                //是文件
                //创建相同文件到要拷贝到的文件夹
//                File file1 = new File(f2, file.getName());
//                file1.createNewFile();
                //并写入相同内容
                //创建输入输出对象并关联文件
                //输入
                FileInputStream fis = new FileInputStream(file);
                //输出,不需要另外创建文件，创建字节输出对象时，
                //如果指定路径文件不存在，会自动创建（前提是要保证他的父级路径是存在的）
                FileOutputStream fos = new FileOutputStream(new File(f2, file.getName()));
                //边读边写，可以创建数组，一次读一个数组，速度更快
                byte[] b = new byte[3];
                int i;
                while ((i = fis.read(b)) != -1) {
                    //读了几个写几个
                    fos.write(b, 0, i);
                }
                //注意字节流没有缓冲区
                //释放资源（关流）
                fos.close();
                fis.close();
            } else if (file.isDirectory()) {
                //是文件夹，递归
                copy(file,new File(f2,file.getName()));
            }
        }
    }
}