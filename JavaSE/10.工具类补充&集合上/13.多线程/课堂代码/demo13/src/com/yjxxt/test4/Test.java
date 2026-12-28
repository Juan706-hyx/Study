package com.yjxxt.test4;

public class Test {
    public static void main(String[] args) {
        SellTickets resource = new SellTickets();
        Thread win1 = new Thread(resource);   win1.setName("1号窗口");
        Thread win2 = new Thread(resource);   win2.setName("2号窗口");
        Thread win3 = new Thread(resource);   win3.setName("3号窗口");

        win1.start();
        win2.start();
        win3.start();
    }
}
