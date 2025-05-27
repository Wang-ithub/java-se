package com.itheima.test;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class Test2 {
    public static void main(String[] args) throws IOException {
        //用4种方式拷贝文件，并统计各自用时
        //1.字节流的基本流，不使用数组//895s
        //2.字节流的基本流，使用数组//6s

        long start = System.currentTimeMillis();
        //创建对象并关联文件
        FileInputStream fis=new FileInputStream("myio\\all.jpg");
        FileOutputStream fos=new FileOutputStream("myio\\cll.jpg");
        //拷贝
        int i;
        //使用数组
        //byte[] b=new byte[1024];
        while ((i=fis.read())!=-1){
            //读到多少写多少
            fos.write(i);
        }
        //关流
        fos.close();
        fis.close();

        long end= System.currentTimeMillis();
        System.out.println(end-start);
    }
}
