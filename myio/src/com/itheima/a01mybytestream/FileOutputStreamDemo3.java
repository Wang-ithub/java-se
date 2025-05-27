package com.itheima.a01mybytestream;

import java.io.FileOutputStream;
import java.io.IOException;

public class FileOutputStreamDemo3 {
    public static void main(String[] args) throws IOException {
        String str="uashiasnkmd";
        String str1="aaaaaaaa";
        String str2="\r\n";
        //将字符串转为字节数组
        byte[] bytes = str.getBytes();
        byte[] bytes1 = str1.getBytes();
        byte[] bytes2 = str2.getBytes();
        //开始对文件写入
        //创建对象并指定文件
        //现在不想清空 想续写，打开续写开关，在该对象构造方法的第二个参数
        FileOutputStream fos=new FileOutputStream("myio\\a.txt",true);
        //写入
        fos.write(bytes);
        //换行\r\n 先回车再换行，Java底层做了优化，也可以单独写，但建议写全
        fos.write(bytes2);
        fos.write(bytes1);
        //释放资源
        fos.close();

    }
}
