package com.yjxxt.test3;

public class Test {
    public static void main(String[] args) throws Exception {
        System.out.println("主线程开始执行....");
        SumThread sum = new SumThread();
        sum.setPriority(Thread.MAX_PRIORITY);    //设置优先级
        //sum.setDaemon(true);                  //设置为后台线程/守护线程
        sum.start();

        int total = 0;
        for (int i = 1; i <= 10 ; i++) {
            if(i == 5){
                Thread.yield();       //主线程让出执行权限
                //sum.join();         //让线程插队
            }
            total = total + i;
            System.out.println(Thread.currentThread().getName()+"执行求和，加数为："+i+",和为："+total);
        }
        System.out.println("主线程结束执行....");
    }
}
