package com.itheima.stringbuilderdemo;

public class StringBuilderDemo1 {
    public static void main(String[] args) {
        //StringBuilder的熟悉

        //创建对象,可以是空参构造，也可以传参数进去
        StringBuilder sb=new StringBuilder();

        //直接打印sb结果不是StringBuilder对象sb的地址值，而是属性值
        //因为StringBuilder内部对这个进行了修改
        System.out.println(sb);

        //添加
        sb.append("Hello");
        System.out.println(sb);
        //什么类型的东西都支持添加
        sb.append("122");
        System.out.println(sb);

        //反转
        sb.reverse();
        System.out.println(sb);

        //获取长度
        int len=sb.length();
        System.out.println(len);

        //将StringBuilder类型的字符串转化为String类型的
        String str = sb.toString();
        System.out.println(str);
        //接下来就可以继续用String类里面的一些方法啥的进行其他操作了
    }
}
