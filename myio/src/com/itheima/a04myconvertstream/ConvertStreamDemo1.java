package com.itheima.a04myconvertstream;

import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.Charset;

public class ConvertStreamDemo1 {
    public static void main(String[] args) throws IOException {
        //熟悉转换流

        //这种方法已经被淘汰，了解一下就好
//        InputStreamReader isr = new InputStreamReader(new FileInputStream("myio\\hh.txt"), "GBK");
//        int i;
//        while ((i=isr.read())!=-1){
//            System.out.print((char)i);
//        }
//        isr.close();


        //下面是jdk11开始有的新方法
        FileReader fr=new FileReader("myio\\hh.txt", Charset.forName("GBK"));
        int i;
        while ((i=fr.read())!=-1){
            System.out.print((char)i);
        }
        fr.close();
    }
}
