package com.yjxxt.test3;

import java.util.InputMismatchException;

public class Test1 {
    public static void main(String[] args) {
         System.out.println("程序开始执行");
         Calculator calculator = new Calculator();

         try {
             System.out.println("准备调用除法方法");
             calculator.divide();
             System.out.println("除法方法调用完毕");
             return;
         }catch (ArithmeticException e){
             System.out.println("执行除法运算时出错了:"+e.getMessage());
             //return;
             System.exit(0); //中止JMV的执行
         }catch (InputMismatchException e){
             System.out.println("对不起，请输入数字字符:"+e.getMessage());
         }catch (Exception e){
             System.out.println("出错了："+e.getMessage());
             System.out.println(e);
             e.printStackTrace();
         }finally {
             System.out.println("try...catch.finally完整执行完毕");
         }
         System.out.println("程序正常结束");
    }
}
