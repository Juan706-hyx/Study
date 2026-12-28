package com.yjxxt.test2;

public class Teacher extends Person{
    private String subject;

    public Teacher() {
    }
    public Teacher(String name, int age, char sex, String subject) {
        super(name, age, sex);
        this.subject = subject;
    }
    @Override
    public void work() {
        System.out.println("朝9晚5，工作很轻松！");
    }
    public void prepare(){
        System.out.println("老师伏案编写教案，准备教学案例，认真备课");
    }


    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }
}
