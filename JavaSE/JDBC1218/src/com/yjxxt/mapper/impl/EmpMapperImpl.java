package com.yjxxt.mapper.impl;

import com.yjxxt.mapper.EmpMapper;
import com.yjxxt.pojo.Emp;
import com.yjxxt.util.JDBCUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

//接口的具体实现类，接口的所有方法在该类中实现
public class EmpMapperImpl implements EmpMapper {

    //查询所有雇员信息
    @Override
    public List<Emp> queryAllEmp() throws SQLException {
      //1. 定义SQL语句
        String sql = "select empno,ename,job,hiredate,sal,deptno from emp";

        //2. 获得连接对象
        Connection connection = JDBCUtil.getConnection();

        //3. 获取操作句柄PrepredStatement  句柄的作用是a. 执行SQL语句 b.绑定参数
        PreparedStatement ps = connection.prepareStatement(sql);

        //4.通过操作句柄执行SQL语句 获得结果集ResultSet  只有select查询才有结果集，增删改的返回值为int(影响的行数)
        ResultSet resultSet = ps.executeQuery();

        // 定义集合 用于存储EMP所有的行数据
        List<Emp> emps = new ArrayList<>();
        //5.处理结果集
        while(resultSet.next()){ //判断结果集是否有数据，有数据则返回true
            int empno = resultSet.getInt("empno");
            String ename = resultSet.getString("ename");
            String job = resultSet.getString("job");
            Date hiredate = resultSet.getDate("hiredate");
            double sal = resultSet.getDouble("sal");
            int deptno = resultSet.getInt("deptno");
            //将获取的值存入对象
            Emp emp = new Emp(empno, ename, job, hiredate, sal, deptno);
            emps.add(emp);
        }
        //6.关闭数据库连接 （Connection，PreparedStatement ，ResultSet）
        JDBCUtil.closeDB(connection, ps, resultSet);
        return emps;
    }

    //根据雇员编号查询雇员信息
    @Override
    public Emp queryEmpByEmpno(int empno1) throws SQLException {

        //1. 定义SQL语句
        String sql = "select empno,ename,job,hiredate,sal,deptno from emp where empno = ? "; // ? 表示占位符 表示这里需要填充一个参数

        // 2. 获得链接对象
        Connection connection = JDBCUtil.getConnection();

        // 3. 获取操作句柄PreparedStatemnt
        PreparedStatement ps = connection.prepareStatement(sql);

        // 4. 绑定参数 执行SQL语句
        ps.setInt(1, empno1);
        ResultSet resultSet = ps.executeQuery();
        Emp emp = null;
        // 5. 处理结果集
        while(resultSet.next()){ //判断结果集是否有数据，有数据则返回true
            int empno = resultSet.getInt("empno");
            String ename = resultSet.getString("ename");
            String job = resultSet.getString("job");
            Date hiredate = resultSet.getDate("hiredate");
            double sal = resultSet.getDouble("sal");
            int deptno = resultSet.getInt("deptno");
            //将获取的值存入对象
            emp = new Emp(empno, ename, job, hiredate, sal, deptno);

        }
        //6.关闭数据库连接 （Connection，PreparedStatement ，ResultSet）
        JDBCUtil.closeDB(connection, ps, resultSet);
        return emp;
    }

    @Override
    public List<Emp> queryEmpsByYearWithSal(int year1, double sal1) throws SQLException {
        String sql = "select empno,ename,job,hiredate,sal,deptno from emp where year(hiredate) = ? and sal > ? ";
        Connection connection = JDBCUtil.getConnection();
        PreparedStatement ps = connection.prepareStatement(sql);
        //绑定参数 执行Sql语句
        ps.setInt(1,year1);
        ps.setDouble(2,sal1);
        ResultSet resultSet = ps.executeQuery();
        List<Emp> emps = new ArrayList<>();
        while(resultSet.next()){
            int empno = resultSet.getInt("empno");
            String ename = resultSet.getString("ename");
            String job = resultSet.getString("job");
            Date hiredate = resultSet.getDate("hiredate");
            double sal = resultSet.getDouble("sal");
            int deptno = resultSet.getInt("deptno");
            //将获取的值存入对象
            Emp emp = new Emp(empno, ename, job, hiredate, sal, deptno);
            emps.add(emp);
        }
        //关闭数据库连接
        JDBCUtil.closeDB(connection, ps, resultSet);
        return emps;
    }

    @Override
    public List<Emp> queryEmpsByJobWithLoc(String job1, String loc1) throws SQLException {
        String sql = "select empno,ename,job,hiredate,sal,deptno from emp where job = ? and deptno = (select deptno from dept where loc = ?)";
        Connection connection = JDBCUtil.getConnection();
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setString(1,job1);
        ps.setString(2,loc1);
        ResultSet resultSet = ps.executeQuery();
        List<Emp> emps = new ArrayList<>();
        while(resultSet.next()){
            int empno = resultSet.getInt("empno");
            String ename = resultSet.getString("ename");
            String job = resultSet.getString("job");
            Date hiredate = resultSet.getDate("hiredate");
            double sal = resultSet.getDouble("sal");
            int deptno = resultSet.getInt("deptno");
            //将获取的值存入对象
            Emp emp = new Emp(empno, ename, job, hiredate, sal, deptno);
            emps.add(emp);
        }
        //关闭数据库连接
        JDBCUtil.closeDB(connection, ps, resultSet);
        return emps;
    }

    @Override
    public int insertEmp(Emp emp) throws SQLException {
        // 定义SQL
        String sql = "insert into emp(empno,ename,job,hiredate,sal,deptno) values(?,?,?,?,?,?)";
        // 获得连接对象
        Connection connection = JDBCUtil.getConnection();
        // 获得操作句柄
        PreparedStatement ps = connection.prepareStatement(sql);
        //设置参数 执行SQL
        ps.setInt(1,emp.getEmpno());
        ps.setString(2,emp.getEname());
        ps.setString(3,emp.getJob());
        //需求将java.util.Date 转化为java.sql.Date
        ps.setDate(4, new java.sql.Date(emp.getHiredate().getTime()));
        ps.setDouble(5,emp.getSal());
        ps.setInt(6,emp.getDeptno());
        //执行SQL语句
        int i = ps.executeUpdate();
        //关闭数据库连接
        JDBCUtil.closeDB(connection, ps, null);
        return i;
    }

    @Override
    public int updateEmp(Emp emp) throws SQLException {
        String sql = "update emp set ename = ?, job = ?, hiredate = ?, sal = ?, deptno = ? where empno = ?";
        Connection connection = JDBCUtil.getConnection();
        PreparedStatement ps = connection.prepareStatement(sql);
        //绑定参数 执行SQL
        ps.setString(1,emp.getEname());
        ps.setString(2,emp.getJob());
        ps.setDate(3, new java.sql.Date(emp.getHiredate().getTime()));
        ps.setDouble(4,emp.getSal());
        ps.setInt(5,emp.getDeptno());
        ps.setInt(6,emp.getEmpno());

        int i = ps.executeUpdate();
        JDBCUtil.closeDB(connection, ps, null);
        return i;
    }

    @Override
    public int deleteEmp(int empno) throws SQLException {
        String sql = "delete from emp where empno = "+ empno;
        Connection connection = JDBCUtil.getConnection();
        PreparedStatement ps = connection.prepareStatement(sql);
        int i = ps.executeUpdate();
        JDBCUtil.closeDB(connection, ps, null);
        return i;
    }
}
