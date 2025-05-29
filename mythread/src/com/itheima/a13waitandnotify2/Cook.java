package com.itheima.a13waitandnotify2;

import java.util.concurrent.ArrayBlockingQueue;

public class Cook extends Thread{

    //定义一个阻塞队列
    ArrayBlockingQueue<String> queue;
    //定义一个构造方法，传入一个阻塞队列
    public Cook(ArrayBlockingQueue<String> queue) {
        this.queue = queue;
    }

    @Override
    public void run() {
        while(true){
            try {
                //只管放就好，put底层会判断队列是否满了，如果满了就会阻塞（开始等待）
                //如果队列不满，就会放进去
                queue.put("包子");
                System.out.println("厨师做了一个包子");
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
