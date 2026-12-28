package com.yjxxt.oop;

import com.yjxxt.test.Student;

import java.sql.Date;

public class Test1 {
    public static void main(String[] args) {
        /*Date now = new Date(new java.util.Date().getTime());
        System.out.println(now);*/

        Student student = new Student(100,"张三",99.5);
        student.sayHello();    //调用公共方法

        //调用公共的setter方法修改属性值
        student.setStuName("李四");
        //调用公共的getter方法获取属性值
        String stuName = student.getStuName();
        System.out.println("学生姓名是："+stuName);
    }
}
