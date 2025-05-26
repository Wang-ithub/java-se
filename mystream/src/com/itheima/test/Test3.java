package com.itheima.test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Test3 {
    public static void main(String[] args) {
        //创建集合
        ArrayList<String> manList = new ArrayList<>();
        ArrayList<String> womanList = new ArrayList<>();
        //添加数据
        Collections.addAll(manList,"王笑笑,1","王笑,2","小楚楚,9","刘b,3");
        Collections.addAll(womanList,"刘邦,4","相遇,5","刘立,6");

        //按要求过滤
        Stream<String> s1 = manList.stream()
                .filter(s -> s.split(",")[0].length() == 3)
                .limit(2);

        Stream<String> s2 = womanList.stream()
                .filter(s -> s.split(",")[0].startsWith("刘"))
                .skip(1);

        //将过滤后的男女姓名合并到一起
//        List<Actor> actorList = Stream.concat(s1, s2)
//                .map(new Function<String, Actor>() {
//                    @Override
//                    public Actor apply(String s) {
//                        //获取到每一个变量再包装成Actor并返回，最终得到Actor类型的流
//                        return new Actor(s.split(",")[0]
//                                , Integer.parseInt(s.split(",")[1]));
//                    }
//                }).collect(Collectors.toList());
//        System.out.println(actorList);

        List<Actor> actorList = Stream.concat(s1, s2)
                .map(s -> new Actor(s.split(",")[0]
                        , Integer.parseInt(s.split(",")[1])))
                .collect(Collectors.toList());
        System.out.println(actorList);


    }
}
