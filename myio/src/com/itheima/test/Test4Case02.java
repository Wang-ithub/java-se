package com.itheima.test;

import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class Test4Case02 {
    public static void main(String[] args) throws IOException {
        //给文件内容排序

        //先把文件里面每一行读取出来并存起来
        //再获取他的序号并进行排序（直接丢在map集合，序号为键，自动排序）
        //最后从map获取内容进行写入

        //创建集合用于存放数据
        ArrayList<String> al=new ArrayList<>();

        BufferedReader br=new BufferedReader(new FileReader("myio\\csb.txt"));

        String s;
        while ((s=br.readLine())!=null){
            //添加到map，排完序再写入
            al.add(s);
        }
        //关流
        br.close();

        BufferedWriter bw=new BufferedWriter(new FileWriter("myio\\newcsb.txt"));
        //排序
        Collections.sort(al, new Comparator<String>() {
            @Override
            public int compare(String o1, String o2) {
                int i = Integer.parseInt(o1.split("\\.")[0]);
                int j = Integer.parseInt(o2.split("\\.")[0]);
                return i-j;
            }
        });
        System.out.println(al);
        for (String string : al) {
            bw.write(string);
            bw.newLine();
        }

        bw.close();
    }
}
