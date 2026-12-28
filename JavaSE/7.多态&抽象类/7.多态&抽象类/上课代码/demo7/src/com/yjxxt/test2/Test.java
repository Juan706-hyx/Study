package com.yjxxt.test2;

import com.yjxxt.test1.Student;

public class Test {
    public static void main(String[] args) {
        //test2();
        test3();
    }
    public static  void test3(){
        Teacher teacher = new Teacher("张雪峰",42,'男',"高考报名指导");
        Developer developer = new Developer("梁文峰",45,'男',"java");

        Person person = developer;
        person.work();
        if(person instanceof Teacher){
            ((Teacher)person).prepare();
        }else if(person instanceof Developer){
            ((Developer)person).learn();
        }

        //Person p = new Person();  //抽象类不能创建对象，但可以被继承，可以定义引用变量
    }

    //测试引用类型的类型转换
    public static void test2(){
        //向上转型
        //Person person = new Teacher("张雪峰",42,'男',"高考报名指导");
        //person.work();

        //向下转型
        //Person person = new Person("张雪峰",42,'男');
        Person person = new Teacher("张雪峰",42,'男',"高考报名指导");
        Teacher teacher = (Teacher) person;
        teacher.work();
    }

    //测试多态
    public static void test1(){
        /*Person person = new Person("刘晓艳",40,'女');
        Teacher teacher = new Teacher("张雪峰",42,'男',"高考报名指导");

        person.work();
        teacher.work();*/

        //Person person = new Teacher("张雪峰",42,'男',"高考报名指导");
        //person.work();

        School school = new School();
        //给形参传递的实参是子类对象
        school.hire(new Teacher("张雪峰",42,'男',"高考报名指导"));
        //定义父类类型的变量来接收返回值
        Person person = school.provide(18000);
        person.work();
    }
}
