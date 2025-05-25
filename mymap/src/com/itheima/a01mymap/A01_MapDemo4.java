package com.itheima.a01mymap;

import java.util.HashMap;
import java.util.Map;

public class A01_MapDemo4 {
    public static void main(String[] args) {
        //Map集合的第三种遍历方式（lambda表达式）

        //创建Map实现类对象并添加元素
        Map<String, String> m = new HashMap<>();
        m.put("a", "b");
        m.put("c", "d");
        m.put("e", "f");

        //lambda表达式进行遍历
        m.forEach((key,value)->System.out.println(key + "=" + value));

    }
}
