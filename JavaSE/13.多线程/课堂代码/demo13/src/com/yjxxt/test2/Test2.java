package com.yjxxt.test2;

public class Test2 {
    public static void main(String[] args) {
        System.out.println("主线程开始执行....");
        test2();
        System.out.println("主线程结束执行....");
    }
    public static void test2(){
        SumRunnable sum = new SumRunnable();
        Thread th = new Thread(sum,"A线程");
        th.start();
    }
    public static void test1(){
        SumThread thread = new SumThread("求和线程");
        thread.setName("A线程");
        thread.start();
    }
}
