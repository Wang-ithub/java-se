package com.itheima.test;

import java.util.Scanner;

public class Test6 {
    public static void main(String[] args) {
        /*某系统数字密码（大于0），比如1983，采用加密方式进行传输
        规则如下：先得到每位数，然后每位数都加上5,再对10求余，最后将所有数字反转，得到一串新数
         */
        //分析
        //用户输入密码,键盘录入
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入密码");
        int num = sc.nextInt();
        //得到密码的位数
        int count = getCount(num);
        //输出观察下
        System.out.println("count:"+count);
        //定义一个数组
        int[] arr=new int[count];
        //在把数据存在数组里面
        getNumArr(num,arr);
        //遍历加5
        getArr(arr,'+',5);
        //打印
        printArr(arr);
        //对10求余
        getArr(arr,'%',10);
        //打印
        printArr(arr);
        //反转
        fanZhuan(arr);
        //打印
        printArr(arr);
        //再把数组里面的数据转化为数字
        //定义一个求和变量
        int sum=getSum(arr);
        //输出加密后的密码
        System.out.println(sum);

        //开始解密
        //分析
        //加密前每个数字用x表示，x的范围是1~9
        //0,1,2,3,4,5 ,6 ,7 ,8 ,9   +5
        //5,6,7,8,9,10,11,12,13,14  %10
        //5,6,7,8,9,0 ,1 ,2 ,3 ,4

        //1.拿到一个加密后的密码，即sum
        //复制一下来操作
        int sum1=sum;
        //2.首先就是拿到每一位数放到数组内
        //定义一个数组
        int[] arr1=new int[count];
        //在把数据存在数组里面
        getNumArr(sum1,arr1);
        printArr(arr1);
        //3.反转
        fanZhuan(arr1);
        //打印
        printArr(arr1);
        //4.根据上面推导的找到原来的
        //加密前每个数字用x表示，x的范围是1~9
        //0,1,2,3,4,5 ,6 ,7 ,8 ,9   +5
        //5,6,7,8,9,10,11,12,13,14  %10
        //5,6,7,8,9,0 ,1 ,2 ,3 ,4
        //得到加密过程中%10得到的那一组数
        getArr1(arr1);
        printArr(arr1);
        //5.-5得到原来的数，但在数组里
        getArr(arr1,'-',5);
        printArr(arr1);
        //6.把他们从数组拿出来
        int sum2=getSum(arr1);
        //输出加密后的密码
        System.out.println(sum2);

    }
    //定义一个方法用来得到数字转化为的数组
    public static void getNumArr(int num,int[] arr){
        //每一轮都得到末尾的数字
        for(int i=0;i< arr.length;i++){
            int ge=num%10;
            num/=10;
            //把每一轮得到的末尾的数字都放在数组里
            arr[arr.length-1-i]=ge;
        }
    }
    //定义一个方法用来打印
    public static void printArr(int[] arr){
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    //创建一个方法用来得到密码位数
    public static int getCount(int num){
        //计数器用来统计密码位数
        int count=0;
        //循环求密码位数
        while (num>0){
            num/=10;
            count++;
        }
        return count;
    }
    public static void fanZhuan(int[] arr){
        for (int i = 0,j= arr.length-1; i < j; i++,j--) {
            //交换
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
        }
    }
    public static int getSum(int[] arr){
        //定义一个求和变量
        int sum=0;
        for (int i = 0; i < arr.length; i++) {
            sum=sum*10+arr[i];
        }
        return sum;
    }
    //创建一个方法用于+-5
    public static void getArr(int[] arr,char ch,int num){
        for (int i = 0; i < arr.length; i++) {
            if(ch=='+'){
                arr[i]+=num;
            }else if(ch=='-'){
                arr[i]-=num;
            } else if (ch=='%') {
                arr[i]%=10;
            }
        }
    }
    public static void getArr1(int[] arr){
        //循环遍历对每一个数分情况判断
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]>=0&&arr[i]<=4){
                arr[i]+=10;
            }
        }

    }
}
