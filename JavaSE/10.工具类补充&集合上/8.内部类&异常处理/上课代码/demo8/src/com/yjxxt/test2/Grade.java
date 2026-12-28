package com.yjxxt.test2;

public class Grade {
    private String name;
    private int number;
    private Master master;    //年级主任

    public class Master{
        private String masterName;
        private char sex;
        private int age;

        public void showInfo(){
            System.out.println("年龄名称："+name+",年龄人数："+Grade.this.number+",主任姓名："+masterName+",主任年龄："+age);
        }

        public Master() {
        }

        public Master(String masterName, char sex, int age) {
            this.masterName = masterName;
            this.sex = sex;
            this.age = age;
        }

        public String getMasterName() {
            return masterName;
        }

        public void setMasterName(String masterName) {
            this.masterName = masterName;
        }

        public char getSex() {
            return sex;
        }

        public void setSex(char sex) {
            this.sex = sex;
        }

        public int getAge() {
            return age;
        }

        public void setAge(int age) {
            this.age = age;
        }
    }

    public void show(){
        System.out.println("年龄名称："+this.name+",年龄人数："+number+",主任姓名："+master.masterName+",主任年龄："+master.age);
    }

    public Grade() {
    }
    public Grade(String name, int number) {
        this.name = name;
        this.number = number;
    }
    public Grade(String name, int number,Master master) {
        //this.name = name;
        //this.number = number;
        this(name,number);
        this.master = master;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public Master getMaster() {
        return master;
    }

    public void setMaster(Master master) {
        this.master = master;
    }
}
