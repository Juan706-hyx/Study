package com.yjxxt.test1;

import java.util.function.Function;
import java.util.function.IntBinaryOperator;
import java.util.function.IntPredicate;

public class Test1 {
    public static void main(String[] args) {
        //Thread thread = new Thread(() -> System.out.println("我是"+Thread.currentThread().getName()));
        //thread.start();

        //int result =  calculateNum((left,right) -> left + right);
        //System.out.println("结果为："+result);

        //printNum(value -> value % 2 == 0);

        Integer result = typeConvert(s ->  Integer.valueOf(s)*100);
        System.out.println("结果为："+result);
    }

    public static int calculateNum(IntBinaryOperator operator){
        int a = 10;
        int b = 20;
        return operator.applyAsInt(a,b);
    }
    public static void printNum(IntPredicate predicate){
        int[] arr = {1,2,3,4,5,6,7,8,9,10};
        for (int i : arr) {
            if (predicate.test(i)){
                System.out.println(i);
            }
        }
    }
    public static <R> R typeConvert(Function<String,R> function){
        String str = "12345";
        R result = function.apply(str);
        return result;
    }
}
