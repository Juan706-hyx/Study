package com.yjxxt.test1;

public class Bird implements Flyable,Runnable{
    @Override
    public void fly() {
        System.out.println("扇动翅膀飞行");
    }

    @Override
    public void eat() {
        System.out.println("鸟吃虫子");
    }

    @Override
    public void run() {
        System.out.println("鸟两个腿在地上交替奔跑");
    }
}
