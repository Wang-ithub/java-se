package com.itheima.mytest;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class Test3 {
    public static void main(String[] args) throws IOException {
        //解密文件
        //对加密文件进行^的反向操作

        FileInputStream fis=new FileInputStream("myio\\bll.jpg");
        FileOutputStream fos=new FileOutputStream("myio\\all.jpg");

        int i;
        while ((i =fis.read())!=-1){
            fos.write(i^2);
        }

        //释放资源（关流）
        fos.close();
        fis.close();
    }
}
