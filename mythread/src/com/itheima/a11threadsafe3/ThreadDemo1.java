package com.itheima.a11threadsafe3;

import com.itheima.a10threadsafe2.MyRunnable;

public class ThreadDemo1 {
    public static void main(String[] args) {
        //lock锁

        //创建任务对象
        com.itheima.a10threadsafe2.MyRunnable mr = new MyRunnable();

        //创建线程对象
        Thread t1 = new Thread(mr);
        Thread t2 = new Thread(mr);
        Thread t3 = new Thread(mr);
        //设置线程名称
        t1.setName("窗口1");
        t2.setName("窗口2");
        t3.setName("窗口3");

        //启动线程
        t1.start();
        t2.start();
        t3.start();

    }
}
