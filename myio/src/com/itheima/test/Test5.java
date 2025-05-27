package com.itheima.test;

import java.io.*;

public class Test5 {
    public static void main(String[] args) throws IOException {
        //程序运行一次就到文件里面改变运行次数的信息，下次运行程序直接到文件里面获取就行

        //改变文件信息，即获取文件信息并判断运行次数，并且给出提示信息

        //获取文件信息
        BufferedReader br = new BufferedReader(new FileReader("myio\\t.txt"));
        String s = br.readLine();
        br.close();
        //System.out.println(s);
        //对文件信息进行判断
        int i = Integer.parseInt(s);
        //运行一次，i++一次
        i++;
        if(i<=3){
            //提示一下已经使用了多少次，文件内使用次数++
            System.out.println("已经使用"+i+"次");
        }else {
            //超过3次
            System.out.println("使用了"+i+"次，免费使用次数用光，欢迎付费继续使用哦");
            //结束使用
            //System.exit(0);
            //App
        }

        BufferedWriter bw = new BufferedWriter(new FileWriter("myio\\t.txt"));
        //写入修改文件数据
        bw.write(i+"");
        //关流
        bw.close();
    }
}
