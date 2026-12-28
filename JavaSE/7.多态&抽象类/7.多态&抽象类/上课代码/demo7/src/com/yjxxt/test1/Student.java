package com.yjxxt.test1;

import java.util.Objects;

public class Student {
    private int stuNo;
    private String stuName;
    private double stuMarks;

    private final String school = "优极限";    //成员变量定义的同时赋初始值

    public Student() {
    }

    public Student(int stuNo, String stuName, double stuMarks) {
        this.stuNo = stuNo;
        this.stuName = stuName;
        this.stuMarks = stuMarks;
    }

    public void show(){
        //局部变量定义之后再赋值
        final int i;
        i = 20;
        System.out.println("学号："+this.stuNo+",姓名："+this.stuName+",成绩："+this.stuMarks);
    }

   /* @Override
    public String toString() {
        return "学号："+this.stuNo+",姓名："+this.stuName+",成绩："+this.stuMarks;
    }*/

    @Override
    public String toString() {
        return "Student{" +
                "stuNo=" + stuNo +
                ", stuName='" + stuName + '\'' +
                ", stuMarks=" + stuMarks +
                ", school='" + school + '\'' +
                '}';
    }

    //obj代表被比较的那个对象
    public boolean equals(Object obj) {
        //将被比较的那个对象转变成它的真实类型
        Student other = (Student)obj;
        return this.stuNo == other.stuNo && this.stuName.equals(other.stuName) && this.stuMarks == other.stuMarks;
    }

    @Override
    public int hashCode() {
        return Objects.hash(stuNo,stuName,stuMarks);
    }

    public int getStuNo() {
        return stuNo;
    }

    public void setStuNo(int stuNo) {
        this.stuNo = stuNo;
    }

    public String getStuName() {
        return stuName;
    }

    public void setStuName(String stuName) {
        this.stuName = stuName;
    }

    public double getStuMarks() {
        return stuMarks;
    }

    public void setStuMarks(double stuMarks) {
        this.stuMarks = stuMarks;
    }
}
