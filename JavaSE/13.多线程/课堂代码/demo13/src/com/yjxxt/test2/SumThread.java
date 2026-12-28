package com.yjxxt.test2;

public class SumThread extends Thread{
    public SumThread() {
    }
    public SumThread(String name) {
        super(name);
    }
    @Override
    public void run() {
        int total = 0;
        for (int i = 1; i <= 100 ; i++) {
            try{
                sleep(1000);
            }catch (Exception e){

            }
            total = total + i;
            //System.out.println(getName()+"执行求和，加数为："+i+",和为："+total);
            System.out.println(Thread.currentThread().getName()+"执行求和，加数为："+i+",和为："+total);
        }
        System.out.println("最终的结果为："+total);
    }
}
