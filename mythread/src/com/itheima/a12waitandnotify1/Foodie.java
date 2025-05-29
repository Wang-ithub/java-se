package com.itheima.a12waitandnotify1;

public class Foodie extends Thread{
    //循环
    //同步代码块
    //判断是否有食物  有
    //判断是否有食物  没有
    @Override
    public void run() {
        while (true){
            synchronized (Desk.lock){
                if(Desk.foodCount==0){
                    System.out.println("没有食物了");
                    break;
                }else {
                    //还有食物
                    //判断食物有没有做好放到桌上
                    if(Desk.foodFlag==0){
                        //桌上没有食物
                        //等待
                        try {
                            Desk.lock.wait();
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                    }else {
                        //桌上有食物

                        System.out.println("吃货正在吃第"+(11-Desk.foodCount)+"份食物");
                        //吃完了，唤醒厨师
                        Desk.lock.notifyAll();
                        //修改食物剩下数量
                        //开吃
                        Desk.foodCount--;
                        //修改桌子上的食物状态
                        Desk.foodFlag=0;
                    }
                }
            }
        }
    }
}
