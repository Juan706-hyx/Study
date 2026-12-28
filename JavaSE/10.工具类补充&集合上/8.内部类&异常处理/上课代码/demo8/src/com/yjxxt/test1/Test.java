package com.yjxxt.test1;

public class Test {
    public static void main(String[] args) {
        Flyable flyable = new Bird();
        flyable.fly();
        flyable.eat();

        if (flyable instanceof Runnable) {
            ((Runnable) flyable).run();
        }
    }
}
