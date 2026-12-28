package com.yjxxt.test1;

public class T1 {
    public static void main(String[] args) {
        System.out.println(test());
    }

    public static int test() {
        try {
            return 10;
        } finally {
            return 20;
        }

    }
}
