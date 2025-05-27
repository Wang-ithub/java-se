package com.itheima.test;

import java.io.*;
import java.util.TreeMap;

public class Test4Case01 {
    public static void main(String[] args) throws IOException {
        //给文件内容排序

        //先把文件里面每一行读取出来并存起来
        //再获取他的序号并进行排序（直接丢在map集合，序号为键，自动排序）
        //最后从map获取内容进行写入

        //创建集合用于存放数据
        TreeMap<Integer,String> tm=new TreeMap<>();

        BufferedReader br=new BufferedReader(new FileReader("myio\\csb.txt"));

        String s;
        while ((s=br.readLine())!=null){
            //添加到map，排完序再写入
            String[] split = s.split("\\.");
            tm.put(Integer.parseInt(split[0]),split[1]);
        }
        //关流
        br.close();

        BufferedWriter bw=new BufferedWriter(new FileWriter("myio\\newcsb.txt"));
        //排序
        for (Integer i : tm.keySet()) {
            //写入
            String str = tm.get(i);
            System.out.println(i + "." + str);
            bw.write(i + "." + str);
            bw.newLine();
        }
        bw.close();
    }
}
