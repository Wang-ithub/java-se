package com.itheima.test;

public class Test8 {
    public static void main(String[] args) {
        /*需求：定义一个方法copyOfRange(int[]arr,int from,int to)
        功能：将数组arr中从索引from（包含from）开始
        到索引to结束（不包含to）的元素复制到新数组中，
        将新数组返回
         */
        //定义一个数组
        int[] arr = {1,2,3,4,5,6,7,8,9};
        //用新数组接收返回值
        int[] newArr = copyOfRange(arr, 2, 5);
        //输出新数组看下
        for (int i = 0; i < newArr.length; i++) {
            System.out.print(newArr[i] + " ");
        }
    }
    //定义一个方法copyOfRange(int[]arr,int from,int to)
    public static int[] copyOfRange(int[]arr,int from,int to) {
        /*功能：将数组arr中从索引from（包含from）开始
        到索引to结束（不包含to）的元素复制到新数组中，
        将新数组返回*/
        //定义数组用来接收新数组
        int[] newArr = new int[to-from];
//        //循环放入
//        for (int i=0; from < to; i++,from++) {
//            newArr[i]=arr[from];
//        }

        //上面注释的一部分还可以用伪造索引的思想来写
        //伪造索引
        int index = 0;
        for (int i = from; i < to; i++) {
            newArr[index++] = arr[i];
        }

        //返回
        return newArr;
    }
}
