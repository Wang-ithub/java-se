package com.itheima.a02interfacedemo2;

public class BasketBallCoach extends Coach{

    public BasketBallCoach() {
    }

    public BasketBallCoach(String name, int age) {
        super(name, age);
    }

    @Override
    public void coach() {
        System.out.println("教打篮球");
    }
}
