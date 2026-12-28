package com.yjxxt.test1;

public interface Flyable {

    public static final double MAX_HEIGHT = 20000;

    public abstract void fly();

    public abstract void eat();

    default public void speed(){
        System.out.println("飞行的速度最高不超过2马赫");
    }
}
