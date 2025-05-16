package com.itheima.methoddemo;

public class MethodDemo1 {
    public static void main(String[] args) {
        //方法定义小技巧：
        //1.我要干什么
        //2.我干这件事需要什么才能完成

        //有个小问题，
        //直接调用
        add(1,2);
        System.out.println(add(2,3));
        //直接输出add
        //System.out.println(&add);//   取地址也取不了，这个方法名不代表他的地址，但数组名是地址
        //赋值调用
        int a=add(3,4);
        System.out.println(a);
    }
    public static int add(int a, int b) {
        return a + b;
    }
}
