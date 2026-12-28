package com.yjxxt.test1;

import java.io.*;

public class Test3 {
    public static void main(String[] args) throws Exception{
        test3();
    }
    public static void test3() throws Exception{
        byte  stuAge = 25;
        int stuNo = 100;
        char stuSex = '男';
        double stuMarks = 99.5;
        boolean married = false;
        String stuName = "张三";

        //准备字节打印流
        PrintWriter ps = new PrintWriter(new BufferedOutputStream(new FileOutputStream("src/com/yjxxt/student.txt")),true);
        ps.println(stuAge);
        ps.println(stuNo);
        ps.println(stuSex);
        ps.println(stuMarks);
        ps.println(married);
        ps.println(stuName);

        ps.close();

    }
    public static void test2() throws Exception{
         Student student = new Student();
        //准备对象字节输出流
        ObjectOutputStream oos = new ObjectOutputStream(new BufferedOutputStream(new FileOutputStream("src/com/yjxxt/student.obj")));
        oos.writeObject(student);
        oos.flush();

        //准备对象字节输入流
        ObjectInputStream ois = new ObjectInputStream(new BufferedInputStream(new FileInputStream("src/com/yjxxt/student.obj")));
        Object object = ois.readObject();
        System.out.println(object);

        //oos.close();
        ois.close();
    }

    public static void test1() throws Exception{
        byte  stuAge = 25;
        int stuNo = 100;
        char stuSex = '男';
        double stuMarks = 99.5;
        boolean married = false;
        String stuName = "张三";

        //准备数据字节输出流
        DataOutputStream dos = new DataOutputStream(new BufferedOutputStream(new FileOutputStream("src/com/yjxxt/student.dat")));
        dos.writeByte(stuAge);
        dos.writeInt(stuNo);
        dos.writeChar(stuSex);
        dos.writeDouble(stuMarks);
        dos.writeBoolean(married);
        dos.writeUTF(stuName);
        dos.flush();

        //准备数据字节输入流
        DataInputStream dis = new DataInputStream(new BufferedInputStream(new FileInputStream("src/com/yjxxt/student.dat")));
        byte age = dis.readByte();
        int no = dis.readInt();
        char sex = dis.readChar();
        double marks = dis.readDouble();
        boolean marry = dis.readBoolean();
        String name = dis.readUTF();

        System.out.println("学号："+no+",年龄："+age+",性别:"+sex+",成绩："+marks+",婚姻状况："+marry+",姓名："+name);

        dis.close();
        dos.close();
    }
}
