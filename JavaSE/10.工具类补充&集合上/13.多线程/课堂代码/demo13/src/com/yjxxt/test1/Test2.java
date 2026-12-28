package com.yjxxt.test1;

import java.io.FileReader;
import java.io.FileWriter;
import java.util.Properties;

public class Test2 {
    public static void main(String[] args) throws Exception{
        //准备参数对象
        Properties properties = new Properties();
        //读取配置文件中的参数到对象中
        properties.load(new FileReader("src/com/yjxxt/school.properties"));
        //获取参数值
        System.out.println("学校名为："+properties.getProperty("school.name"));
        System.out.println("学校地址为："+properties.getProperty("school.loc"));
        System.out.println("联系电话为："+properties.getProperty("school.tel"));
        System.out.println("邮箱为："+properties.getProperty("school.email"));

        //修改或添加参数值
        properties.setProperty("school.email","yjxxt@qq.com");
        properties.setProperty("school.headmaster","向老师");
        properties.store(new FileWriter("src/com/yjxxt/school.properties"),"修改了邮箱地址");
    }
}
