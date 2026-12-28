package com.yjxxt.test2;

public class OuterClassTest {
    public static void main(String[] args) {
        OuterClass outer = new OuterClass();
        outer.test1();

        outer.test2(new Parent() {
                        @Override
                        public void show1() {
                            System.out.println("这是show1()方法的输出");
                        }
                        @Override
                        public void show2() {
                            System.out.println("这是show2()方法的输出");
                        }
                    });
    }
}
