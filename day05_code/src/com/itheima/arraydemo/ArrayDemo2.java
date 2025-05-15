package com.itheima.arraydemo;

public class ArrayDemo2 {
    public static void main(String[] args) {
        //数组的动态初始化
        //创建数组,这个时候就不能简写了，会报错！要加new int
        int[] arr=new int[3];
        System.out.println(arr[0]);
        //像这样创建数组只标明了数组里面元素个数，此时会默认初始化，不同数组默认初始化的内容也不一样
        //如下
        //整数类型 0
        //小数类型 0.0
        //字符类型 '/u0000' 空格
        //布尔类型 false
        //引用数据类型 null（String就是引用数据类型，目前可以大概认为除了上面四种类型外都是引用数据类型
    }
}
