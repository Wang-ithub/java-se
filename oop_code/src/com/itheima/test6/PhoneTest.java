package com.itheima.test6;

public class PhoneTest {
    public static void main(String[] args) {
        /*定义数组存储3部手机对象
        手机的属性：品牌，价格，颜色
        要求：计算出3部手机的平均价格
         */

        //定义数组
        Phone[] arr=new Phone[3];

        //创建手机对象
        Phone p1=new Phone("小米",1999,"黑色");
        Phone p2=new Phone("华为",3999,"白色");
        Phone p3=new Phone("魅族",2999,"绿色");

        //存入数组
       arr[0]=p1;
       arr[1]=p2;
       arr[2]=p3;

       //计算平均价格
        //求和变量
        double sum=0;
        for (int i = 0; i < arr.length; i++) {
            //
            Phone p=arr[i];
            sum+=p.getPrice();
        }
        System.out.println(sum/arr.length);

//        //求和
//        double pjs = (p1.getPrice() + p2.getPrice() + p3.getPrice())/3;
//        //输出
//        System.out.println(pjs);

    }
}
