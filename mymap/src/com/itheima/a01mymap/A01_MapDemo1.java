package com.itheima.a01mymap;

import java.util.HashMap;
import java.util.Map;

public class A01_MapDemo1 {
    public static void main(String[] args) {
        //熟悉双列集合的顶层接口map的常用方法

        //多态的方式创建map实现类的对象
        Map<String, String> m = new HashMap<>();
        //添加元素,添加的的键存在时会覆盖前面的信息，并返回被覆盖的值
        m.put("麦动","5");
        m.put("看师傅","6");
        m.put("劳达","7");
        //m.put("脉动","6");

        //删除
        //m.remove("麦动");

        //清空
        //m.clear();

        //是否包含指定的键
        //System.out.println(m.containsKey("脉动"));

        //是否包含指定的值
        //System.out.println(m.containsValue("5"));

        //判断是否为空
        //System.out.println(m.isEmpty());

        //集合长度
        System.out.println(m.size());

        //输出
        System.out.println(m);


    }
}
