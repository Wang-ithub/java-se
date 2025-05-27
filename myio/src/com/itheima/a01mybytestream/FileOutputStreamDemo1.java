package com.itheima.a01mybytestream;

import java.io.FileOutputStream;
import java.io.IOException;

public class FileOutputStreamDemo1 {
    public static void main(String[] args) throws IOException {
        //熟悉字节输出流写出数据（操作文件）

        //创建FileOutputStream对象
        FileOutputStream fos=new FileOutputStream("myio\\a.txt");
        //进行输出
        fos.write(98);
        //释放资源
        fos.close();


    }
}
