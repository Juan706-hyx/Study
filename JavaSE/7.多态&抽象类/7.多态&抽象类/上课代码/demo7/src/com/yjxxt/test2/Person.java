package com.yjxxt.test2;

public abstract class Person {
    private String name;
    private int age;
    private char sex;

    public Person() {
    }
    public Person(String name, int age, char sex) {
        this.name = name;
        this.age = age;
        this.sex = sex;
    }

    /*public void work(){
        System.out.println("8:30上班，5:30下班，工作很辛苦！");
    }*/
    public abstract void work();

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
}
