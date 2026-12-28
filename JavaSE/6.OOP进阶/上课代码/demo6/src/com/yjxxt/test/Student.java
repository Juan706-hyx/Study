package com.yjxxt.test;

public class Student {
    private int stuNo;
    private String stuName;
    private double stuMarks;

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
        if(stuMarks < 0 || stuMarks > 150){
            return;
        }
        this.stuMarks = stuMarks;
    }

    private void show1(){
        System.out.println("学号："+stuNo+",姓名："+this.stuName+",成绩："+this.stuMarks);
    }
    public void sayHello(){
        show1();
    }

    public Student() {
    }
    public Student(int stuNo, String stuName, double stuMarks) {
        this.stuNo = stuNo;
        this.stuName = stuName;
        this.stuMarks = stuMarks;
    }
}
