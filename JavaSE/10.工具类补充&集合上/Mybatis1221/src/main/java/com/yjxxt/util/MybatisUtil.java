package com.yjxxt.util;

import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;

import java.io.IOException;
import java.io.InputStream;

/**
 * mybatis工具类
 * 他做两个事情：
 *     得到SQLSessionFactory对象
 *     得到SqlSession对象
 */

public class MybatisUtil {
   static SqlSessionFactory sqlSessionFactory = null;

    //使用static静态块获取SQLSessionFactory对象
    static{
       try{
           // 因为mybatis-config.xml在resources类路径目录下，所以路径为"/mybatis-config.xml"
           String resource = "mybatis-config.xml";
//           通过mybatis内置的工具类加载核心配置文件，得到一个字节输入流
           InputStream inputStream = Resources.getResourceAsStream(resource);
           // 通过字节输入流，得到SQLSessionFactory对象
           sqlSessionFactory  = new SqlSessionFactoryBuilder().build(inputStream);
       }catch (IOException e){
           e.printStackTrace();
       }
    }

    //定义一个静态方法，用于获取SqlSession对象
    public static SqlSession getSqlSession(){
        return sqlSessionFactory.openSession();
    }
}
