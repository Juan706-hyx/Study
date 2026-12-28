package com.yjxxt.test1;

public class StudentTest {
    public static void main(String[] args) {
        //test1();
        test2();
    }

    public static void test2(){
        Student stu1 = new Student(100,"张三",99);
        Student stu2 = new Student(100,"张三",99);

        System.out.println(stu1 == stu2);          //比较引用变量中存储的地址值
        System.out.println(stu1.equals(stu2));     //比较堆内存中对象的属性值
        System.out.println(stu1.hashCode()+","+stu2.hashCode());
    }

    public static void test1(){
        final Student student = new Student(100,"张三",99.5);

        //student = new Student(100,"张三",88.5);   //改变了引用变量中的地址值

        student.setStuMarks(88.5);                 //没改变引用变量中的地址值，只改变了属性值

        System.out.println(student.toString());
    }
}
