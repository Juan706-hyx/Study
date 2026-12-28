package com.yjxxt.util;

import java.sql.*;

/**
 * JDBC工具类
 *   主要作用：
 *      1. 加载驱动
 *      2. 提供两个静态方法，获取连接对象Connection和关闭连接对象
 */
public class JDBCUtil {

//    声明四大驱动信息
    // 驱动信息  告诉Java程序 要连接的数据库的信息
    public static final String DRIVER = "com.mysql.cj.jdbc.Driver";
    // 数据库的链接地址，告诉Java程序你要去哪里连接数据库
    public static final String URL = "jdbc:mysql://localhost:3306/db98?serverTimezone=UTC";
    // 数据库的用户名
    public static final String USER = "root";
    // 数据库的密码
    public static final String PASSWORD = "123456";

    // 加载驱动 随着类加载自动完成数据库驱动信息的加载
    static{
        try {
            Class.forName(DRIVER);
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    // 获得连接对象
    public static Connection getConnection() throws SQLException {

        //通过驱动管理器获得Connection
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    // 关闭连接对象
    public static void closeDB(Connection connection, PreparedStatement ps, ResultSet rs){
       // 关闭连接原则： 先开的后关   后开的先关
        if (rs != null) {
            try {
                rs.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        if (ps != null) {
            try {
                ps.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        if (connection != null) {
            try {
                connection.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

}
