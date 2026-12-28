package com.yjxxt.test;

public class Subject {
    private int subNo;
    private String subName;
    protected int grade;

    public Subject() {
    }
    public Subject(int subNo, String subName, int grade) {
        this.subNo = subNo;
        this.subName = subName;
        this.grade = grade;
    }

    public int getSubNo() {
        return subNo;
    }

    public void setSubNo(int subNo) {
        this.subNo = subNo;
    }

    public String getSubName() {
        return subName;
    }

    public void setSubName(String subName) {
        this.subName = subName;
    }

    public int getGrade() {
        return grade;
    }

    public void setGrade(int grade) {
        this.grade = grade;
    }
}
