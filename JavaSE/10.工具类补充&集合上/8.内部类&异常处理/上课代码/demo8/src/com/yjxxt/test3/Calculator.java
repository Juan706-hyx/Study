package com.yjxxt.test3;

import java.io.FileInputStream;
import java.io.InputStream;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Calculator {
    public void divide() throws ArithmeticException, InputMismatchException,Exception {
        Scanner input = new Scanner(System.in);
        System.out.print("请输入被除数：");
        int num1 = input.nextInt();
        System.out.print("请输入除数：");
        int num2 = input.nextInt();

        //除数为1时也报错
        if(num2 == 1){
           throw  new Exception("除数不能为1");
        }

        int result = num1 / num2;
        System.out.println("结果为："+result);

        //FileInputStream fis = new FileInputStream("src/com/yjxxt/test3/Calculator.java");
    }
}
