package com.itheima.test;

import java.util.ArrayList;

public class Test6 {
    public static void main(String[] args) {
        ArrayList<Phone> list = new ArrayList<>();

        Phone p1 = new Phone("华为", 1000);
        Phone p2 = new Phone("小米", 500);
        Phone p3 = new Phone("苹果", 10000);

        list.add(p1);
        list.add(p2);
        list.add(p3);

        ArrayList<Phone> list2 =  Phone(list);
        for (int i = 0; i < list2.size(); i++) {
            System.out.println(list2.get(i).getBrand()+","+list2.get(i).getPrice());
        }

    }

    public static ArrayList Phone(ArrayList<Phone> list) {
        ArrayList<Phone> result = new ArrayList<>();
        for (int i = 0; i < list.size(); i++) {
            int price = list.get(i).getPrice();
            if(price<1500){
                result.add(list.get(i));
            }
        }
        return result;
    }
}
