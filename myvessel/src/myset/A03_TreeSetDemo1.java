package myset;

import java.util.TreeSet;

public class A03_TreeSetDemo1 {
    public static void main(String[] args) {
        //存储整数并进行排序
        TreeSet<Integer> ts = new TreeSet<>();
        ts.add(1);
        ts.add(6);
        ts.add(3);
        ts.add(14);
        ts.add(5);

        System.out.println(ts);
    }
}
