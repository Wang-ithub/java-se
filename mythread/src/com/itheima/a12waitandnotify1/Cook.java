package com.itheima.a12waitandnotify1;

public class Cook extends Thread{
    //循环
    //同步代码块
    //判断是否有食物  有
    //判断是否有食物  没有


    @Override
    public void run() {
        while(true){
            synchronized (Desk.lock){
                if(Desk.foodCount==0){
                    //没有食物了
                    break;
                }else {
                    //还有食物可以做
                    //判断桌子上是否有食物
                    if(Desk.foodFlag==1){
                        //桌子上有食物
                        //等待
                        try {
                            Desk.lock.wait();
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                    }else {
                        //桌子上没有食物
                        //做食物
                        System.out.println("厨师正在做第" + (11-Desk.foodCount) + "份食物");
                        //修改桌子上的食物状态
                        Desk.foodFlag=1;
                        //唤醒吃货
                        Desk.lock.notifyAll();
                    }
                }
            }
        }
    }
}
