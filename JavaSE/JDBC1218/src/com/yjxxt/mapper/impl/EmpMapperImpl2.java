package com.yjxxt.mapper.impl;

import com.yjxxt.mapper.EmpMapper2;
import com.yjxxt.pojo.Emp;
import com.yjxxt.util.JDBCUtil;
import org.apache.commons.dbutils.DbUtils;
import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.BeanHandler;
import org.apache.commons.dbutils.handlers.BeanListHandler;
import org.apache.commons.dbutils.handlers.ScalarHandler;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class EmpMapperImpl2 implements EmpMapper2 {
    Connection connection = JDBCUtil.getConnection();
    //3.创建QueryRunner对象
    QueryRunner qr = new QueryRunner();

    public EmpMapperImpl2() throws SQLException {
    }

    @Override
    public List<Emp> findAllEmp() throws SQLException {
        //1. 定义SQL语句
        String sql = "select empno,ename,job,hiredate,sal,deptno from emp";
        //2.获得连接对象
        Connection connection = JDBCUtil.getConnection();
        //3.创建QueryRunner对象
        QueryRunner qr = new QueryRunner();
        List<Emp> emps = qr.query(connection, sql, new BeanListHandler<>(Emp.class));
        DbUtils.closeQuietly(connection);
        return emps;
    }

    @Override
    public Emp findEmpByEmpno(int empno1) throws SQLException {
        String sql = "select empno,ename,job,hiredate,sal,deptno from emp where empno = ? ";
        //2.获得连接对象
        Connection connection = JDBCUtil.getConnection();
        //3.创建QueryRunner对象
        QueryRunner qr = new QueryRunner();
        Emp emp = qr.query(connection, sql, new Object[]{empno1}, new BeanHandler<>(Emp.class));
        DbUtils.closeQuietly(connection);
        return emp;
    }

    @Override
    public List<Emp> findEmpBySalAndDeptno(double sal1, int deptno1) throws SQLException {
        String sql = "select empno,ename,job,hiredate,sal,deptno from emp where sal > ? and deptno = ?";
        //2.获得连接对象
        Connection connection = JDBCUtil.getConnection();
        //3.创建QueryRunner对象
        QueryRunner qr = new QueryRunner();
        List<Emp> emps = qr.query(connection, sql, new Object[]{sal1, deptno1}, new BeanListHandler<>(Emp.class));
        DbUtils.closeQuietly(connection);
        return emps;
    }

    @Override
    public Long findEmpCount() throws SQLException {
        String sql = "select count(*) from emp where deptno=20";
        Long i = qr.query(connection, sql, new ScalarHandler<Long>());
        DbUtils.closeQuietly(connection);
        return i;
    }

    @Override
    public int insertEmp(Emp emp) throws SQLException {
        int i = 0;
        try{
            String sql = "insert into emo(empno,ename,job,hiredate,sal,deptno) values(?,?,?,?,?)";
            connection.setAutoCommit(false);
            i = qr.update(connection, sql, emp.getEmpno(), emp.getEname(), emp.getJob(), emp.getHiredate(), emp.getSal(), emp.getDeptno());
            connection.commit();
        }catch (Exception e){
            e.printStackTrace();
            connection.rollback();
        }finally {
            DbUtils.closeQuietly(connection);
        }
            return i;

    }


    /**
     * 使用JDBC完成
     *     1. 根据输入的月份和部门号，求该月入职并且工资超过该部门平均工资的雇员信息
     *     2. 根据指定的职位求出该职位在指定工作有多少人工作
      */


}
