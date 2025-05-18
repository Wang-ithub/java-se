package com.itheima.stringbuilderdemo;

public class StringBuilderDemo4 {
    public static void main(String[] args) {
        /*定义一个方法，把int数组中的数据按照指定的格式拼接成一个字符串返回，
        调用该方法，并在控制台输出结果。
        例如，数组为int[] arr = {1,2,3};
        执行方法后的输出结果为：[1, 2, 3]*/

        //定义一个数组
        int[] arr = {1, 2, 3};

        //调用方法
        System.out.println(toStr(arr));
    }

    //定义一个方法，把int数组中的数据按照指定的格式拼接成一个字符串返回
    //例如，数组为int[] arr = {1,2,3};
    //执行方法后的输出结果为：[1, 2, 3]
    public static String toStr(int[] arr) {
        StringBuilder sb=new StringBuilder("[");
        for (int i = 0; i < arr.length; i++) {
            if(i==arr.length-1){
                sb.append(arr[i]);
            }else{
                sb.append(arr[i]+",");
            }
        }
        return sb.append("]").toString();
    }
}
