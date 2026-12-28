package com.yjxxt.test2;

public class OuterClass {

    public void test1(){
        /*class InnerClass extends Parent{
            @Override
            public void show1() {
                System.out.println("这是show1()方法的输出");
            }

            @Override
            public void show2() {
                System.out.println("这是show2()方法的输出");
            }
        }
        InnerClass inner = new InnerClass();*/

        Parent inner = new Parent() {
                                @Override
                                public void show1() {
                                    System.out.println("这是show1()方法的输出");
                                }
                                @Override
                                public void show2() {
                                    System.out.println("这是show2()方法的输出");
                                }
                        };
        inner.show1();
        inner.show2();
    }

    public void test2(Parent parent){
        parent.show1();
        parent.show2();
    }
}
