package com.yjxxt.test;

public class Person {
    private String name;
    private int age;
    private char sex;
    protected double height = 1.8;

    protected void work(int hours){
        System.out.println(name+"工作时长为："+hours+"小时，很辛苦！");
    }
    protected Person getPerson(){
        return new Person();
    }
    public void sayHello(){
        System.out.println("大家好，我是一个人，我的姓名是："+this.name+",年龄是："+this.age+",性别是："+this.sex);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public char getSex() {
        return sex;
    }

    public void setSex(char sex) {
        this.sex = sex;
    }

    public Person() {
    }

    public Person(String name, int age, char sex) {
        this.name = name;
        this.age = age;
        this.sex = sex;
    }
}
