package com.yjxxt.test1;

import java.io.Serial;
import java.io.Serializable;

public class Student implements Serializable {
    @Serial
    private static final long serialVersionUID = 5410554787672136339L;
    private byte  stuAge = 25;
    private int stuNo = 100;
    private char stuSex = '男';
    private transient double stuMarks = 99.5;
    private boolean married = false;
    private String stuName = "张三";

    private String stuPhone = "15973118899";

    public Student() {
    }

    public Student(byte stuAge, int stuNo, char stuSex, double stuMarks, boolean married, String stuName) {
        this.stuAge = stuAge;
        this.stuNo = stuNo;
        this.stuSex = stuSex;
        this.stuMarks = stuMarks;
        this.married = married;
        this.stuName = stuName;
    }

    @Override
    public String toString() {
        return "Student{" +
                "stuAge=" + stuAge +
                ", stuNo=" + stuNo +
                ", stuSex=" + stuSex +
                ", stuMarks=" + stuMarks +
                ", married=" + married +
                ", stuName='" + stuName + '\'' +
                '}';
    }

    public byte getStuAge() {
        return stuAge;
    }

    public void setStuAge(byte stuAge) {
        this.stuAge = stuAge;
    }

    public int getStuNo() {
        return stuNo;
    }

    public void setStuNo(int stuNo) {
        this.stuNo = stuNo;
    }

    public char getStuSex() {
        return stuSex;
    }

    public void setStuSex(char stuSex) {
        this.stuSex = stuSex;
    }

    public double getStuMarks() {
        return stuMarks;
    }

    public void setStuMarks(double stuMarks) {
        this.stuMarks = stuMarks;
    }

    public boolean isMarried() {
        return married;
    }

    public void setMarried(boolean married) {
        this.married = married;
    }

    public String getStuName() {
        return stuName;
    }

    public void setStuName(String stuName) {
        this.stuName = stuName;
    }
}
