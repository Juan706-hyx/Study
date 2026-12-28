package com.yjxxt.test2;

public class SumRunnable implements Runnable{
    @Override
    public void run() {
        int total = 0;
        for (int i = 1; i <= 100 ; i++) {
            try{
                Thread.sleep(1000);
            }catch (Exception e){

            }
            total = total + i;
            System.out.println(Thread.currentThread().getName()+"执行求和，加数为："+i+",和为："+total);
        }
        System.out.println("最终的结果为："+total);
    }
}
