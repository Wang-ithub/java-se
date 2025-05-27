package com.itheima.test;

import java.io.*;

public class Test3 {
    public static void main(String[] args) throws IOException {
        //3.字节流的缓冲流，不使用数组//12s
        //4.字节流的缓冲流，使用数组//1s

        long start = System.currentTimeMillis();

        //创建对象并关联文件
        BufferedInputStream bis=new BufferedInputStream(new FileInputStream("myio\\all.jpg"));
        BufferedOutputStream bos=new BufferedOutputStream(new FileOutputStream("myio\\cll.jpg"));

        //拷贝
        int i;
        byte[] b=new byte[1024];
        while ((i=bis.read(b))!=-1){
            bos.write(b,0,i);
        }

        //关流
        bos.close();
        bis.close();

        long end = System.currentTimeMillis();
        System.out.println(end-start);
    }
}
