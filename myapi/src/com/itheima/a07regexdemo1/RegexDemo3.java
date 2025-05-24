package com.itheima.a07regexdemo1;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RegexDemo3 {
    public static void main(String[] args) {
        //爬虫

        //给一段文本
        String str="我举手你客户i怒江你给1ini怒江你iji2你那将你2内裤1你们xnabih";

        //创建正则表达式的对象（规则）
        Pattern p=Pattern.compile("[a-zA-Z]+");

        //获取文本匹配器的对象（帮忙找文本的对象）
        //拿着m去str里面找符合p的字串
        Matcher m=p.matcher(str);

        //循环获取
        //m.find找到符合要求文本后会在底层记录其 开始索引 和 结束索引+1，
        //在下一次循环又从 结束索引+1 开始找，并且返回true
        while (m.find()){
            //m.group:根据find记录的索引截取字串并输出
            System.out.println(m.group());
        }
    }
}
