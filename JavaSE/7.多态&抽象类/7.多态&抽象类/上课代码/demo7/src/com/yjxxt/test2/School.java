package com.yjxxt.test2;

public class School {

    //方法形参的多态
    public void hire(Person person){
        person.work();
    }
    //方法返回值的多态
    public Person provide(int money){
        if (money > 10000){
            return new Developer("梁文峰",45,'男',"java");
        }else{
            return new Teacher("马云",25,'男',"英语");
        }
    }
}
