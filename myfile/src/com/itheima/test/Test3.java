package com.itheima.test;

import java.io.File;

public class Test3 {
    public static void main(String[] args) {
        //统计一个文件夹里面每种文件的个数并打印（考虑子文件夹）

        //创建对象并指定路径
        File f1=new File("D:\\Java\\bbb");
        //遍历文件夹
        File[] files = f1.listFiles();
        int txtCount=0;
        int xlsCount=0;
        for(File f:files){
            if(f.isDirectory()){
                //是子文件夹
                //遍历子文件夹
                File[] files1 = f.listFiles();
                for (File file : files1) {
                    if ( file.getName().endsWith(".txt")) {
                        txtCount++;
                    }else if ( file.getName().endsWith(".xls")) {
                        xlsCount++;
                    }
                }
            }
            //不是子文件夹
            //直接获取文件类型并计数
            if ( f.getName().endsWith(".txt")) {
               txtCount++;
            }else if ( f.getName().endsWith(".xls")) {
                xlsCount++;
            }
        }
        System.out.println("txt:"+txtCount);
        System.out.println("xls:"+xlsCount);
    }
}
