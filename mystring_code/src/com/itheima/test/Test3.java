package com.itheima.test;

public class Test3 {
    public static void main(String[] args) {
        /*定义一个方法，把int数组中的数据按照指定的格式拼接成一个字符串返回，
        调用该方法，并在控制台输出结果
        例如：数组为int[] arr = {1,2,3};
        改为：[1, 2, 3]
         */

        //定义一个数组
        int[] arr = {1,2,3};

        //调用方法
        String str = arrToString(arr);
        System.out.println(str);

    }

    //定义一个方法，把int数组中的数据按照指定的格式拼接成一个字符串返回
    public static String arrToString(int[] arr) {
        //给字符串开个头
        String str="[";
        //遍历获取数组里面每一个字符
        for (int i = 0; i < arr.length; i++) {
            //开始拼接
            //判断，当i=arr.length-1时，不要添加，
            if(i==arr.length-1){
                str+=arr[i];
            }else {
                str+=arr[i]+",";
            }
        }
        str+="]";
        return str;
    }
}
