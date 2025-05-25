package myset;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class A01_SetDemo1 {
    public static void main(String[] args) {
        //利用set系列的集合，添加字符串，并使用多种方式遍历

        //创建set集合对象
        Set<String> s=new HashSet<String>();
        //添加元素
        s.add("zhangsan");
        s.add("lisi");
        s.add("wangwu");

        //迭代器遍历
        //创建迭代器对象
        Iterator<String> it = s.iterator();
        //循环获取
        while(it.hasNext()) {
            System.out.println(it.next());
        }
        System.out.println("-----------------------");

        //增强for遍历
        for (String str : s) {
            System.out.println(str);
        }
        System.out.println("-----------------");

        //lambda遍历
        s.forEach(str->System.out.println(str));
    }
}
