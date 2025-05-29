package com.itheima.test1;

public class Test {
    public static void main(String[] args) {
        //创建两个线程表示买票的窗口
        MyThread t1 = new MyThread();
        MyThread t2 = new MyThread();
        //设置名字
        t1.setName("窗口1");
        t2.setName("窗口2");
        //启动线程
        t1.start();
        t2.start();
    }
}
