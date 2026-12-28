package com.yjxxt.oop;

import com.yjxxt.test.Student;
import com.yjxxt.test.Teacher;

public class Test3 {
    public static void main(String[] args) {
        Teacher teacher = new Teacher();
        teacher.setName("张雪峰");     //继承的方法
        teacher.setSex('男');         //继承的方法
        teacher.setAge(42);          //继承的方法
        teacher.setCourseName("高考报名指导");  //子类新增的方法

        teacher.work(8);
    }
}
