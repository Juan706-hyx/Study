package com.yjxxt.test4;

public class SellTickets implements Runnable{
    private int tickets = 120;
    private Object obj = new Object();  //同步监视器，监视器对象上有一把锁

    @Override
    public void run() {
         /*while (true) {
           //synchronized (obj) {
            synchronized (this) {
                if (tickets <= 0) {
                    return;
                }
                try {
                    Thread.sleep(10);
                } catch (Exception e) {

                }
                System.out.println(Thread.currentThread().getName() + "卖出一张票，还剩" + (--tickets) + "张");
            }
        }*/
        while (tickets > 0){
            sell();
        }
    }

    public synchronized void sell(){
        if (tickets <= 0) {
            return;
        }
        try {
            Thread.sleep(10);
        } catch (Exception e) {

        }
        System.out.println(Thread.currentThread().getName() + "卖出一张票，还剩" + (--tickets) + "张");
    }

}
