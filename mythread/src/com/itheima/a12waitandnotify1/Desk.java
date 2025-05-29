package com.itheima.a12waitandnotify1;

public class Desk {

    //桌子上有没有食物
    public static int foodFlag = 0;

    //食物总数量
    public static int foodCount = 10;

    //锁
    public static Object lock = new Object();
}
