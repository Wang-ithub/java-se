package com.itheima.a07threadmethod4;

public class MyThread1 extends Thread{
    @Override
    public void run() {
        for (int i = 0; i < 100; i++) {
            System.out.println(Thread.currentThread().getName()+":"+i);

            //礼让线程
            //本次执行完将CPU执行权出让，但有可能再抢到
            //礼让线程的目的是让其他线程有执行的机会，但是不能保证一定礼让成功
            Thread.yield();
        }
    }
}
