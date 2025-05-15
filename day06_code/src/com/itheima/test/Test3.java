package com.itheima.test;

public class Test3 {
    public static void main(String[] args) {
        //定义方法，比较两个长方形的面积
        //调用方法分别用两个变量接收
        double area1=getArea(2,4);
        double area2=getArea(2,4);
        //比较
        if(area1>area2){
            System.out.println("area1比area2大");
        } else if (area1<area2) {
            System.out.println("area1比area2小");
        }else {
            System.out.println("一样大");
        }
    }
    //定义方法求长方形的面积
    public static double getArea(double len,double width) {
        return (len+width)*2;
    }
}
