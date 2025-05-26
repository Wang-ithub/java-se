package com.ithiema.test;

import java.util.ArrayList;
import java.util.Collections;

public class Test1 {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();
        Collections.addAll(list,"a,11","b,22","c,33");

        Student[] array = list.stream().map(Student::new).toArray(Student[]::new);
        for (Student o : array) {
            System.out.println(o);
        }
    }
}
