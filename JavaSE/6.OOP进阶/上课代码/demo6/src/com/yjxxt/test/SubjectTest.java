package com.yjxxt.test;

public class SubjectTest extends Subject{
    public static void main(String[] args) {
        Subject subject = new Subject();
        subject.setSubName("语文");
        System.out.println("课程名称是："+subject.getSubName());

        subject.grade = 10;    //在同一个包中，可以通过对象来访问protected成员或default成员
        System.out.println("课程学分是："+subject.grade);
    }

    public void show(){
        System.out.println("课程学分是："+grade);  //在同一个包中，可以直接访问protected成员或default成员
    }

}
