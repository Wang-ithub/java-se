package com.itheima.a01exceptiondemo;

public class ExceptionDemo4 {
    public static void main(String[] args) {
        //异常中的常见方法

        int[] arr = new int[10];

        try {
            arr[10]=1;
        } catch (ArrayIndexOutOfBoundsException e) {
//            //1.
//            String message = e.getMessage();
//            System.out.println(message);
//
//            //2.
//            System.out.println("==============");
//            String str = e.toString();
//            System.out.println(str);

            //3.
            //System.out.println("==============");
            e.printStackTrace();
        }

        System.out.println("aaa");
    }
}
