package com.itheima.a02systemdemo1;

public class SystemDemo2 {
    public static void main(String[] args) {
        //数组拷贝

        //两个注意点
        //1.如果数组里面是基本数据类型，那么两个数组里面元素类型必须要是一致的
        //2.如果是引用数据类型，子类可以复制给父类
        //3.超出范围也会报错

        int[] arr={1,2,3,4,5,6,7,8,9,10};
        double[] arr2=new double[10];
        int[] arr3=new int[10];

        System.arraycopy(arr,0,arr2,4,3);//0 0 0 0 1 2 3 0 0 0

        //System.arraycopy(arr,6,arr3,2,3);//0 0 7 8 9 0 0 0 0 0

        for (int i = 0; i < arr2.length; i++) {
            System.out.print(arr2[i]+" ");
        }

    }
}
