package com.yjxxt.test1;

public class Plane implements Flyable,Runnable{
    @Override
    public void fly() {
        System.out.println("飞机靠引擎飞行");
    }

    @Override
    public void eat() {
        System.out.println("飞机加油才能飞行");
    }

    @Override
    public void run() {
        System.out.println("飞机靠轮子在地面滑行");
    }
}

