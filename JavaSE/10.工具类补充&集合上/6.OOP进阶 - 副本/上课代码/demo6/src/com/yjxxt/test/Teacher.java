package com.yjxxt.test;

public class Teacher extends Person{
    private String courseName;

    double height = 1.9;

    public void work(int time){
        super.work(8);    //调用父类中继承下来的，且被覆盖掉的那个work方法
        System.out.println("但更有成就感！我的身高是："+super.height);
    }
    protected Teacher getPerson(){
        return new Teacher();
    }

    public Teacher() {
    }
    public Teacher(String courseName) {
        this.courseName = courseName;
    }
    public void teach(){
        System.out.println("我教授的课程是："+this.courseName);
    }

    public String getCourseName() {
        return courseName;
    }
    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }
}
