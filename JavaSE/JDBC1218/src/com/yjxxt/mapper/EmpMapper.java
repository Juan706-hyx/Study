package com.yjxxt.mapper;

import com.yjxxt.pojo.Emp;

import java.sql.SQLException;
import java.util.List;

//对外暴露的接口，用于操作数据库的EMP表  所有的方法写在接口中
public interface EmpMapper {

    //查询所有员工信息
    public List<Emp> queryAllEmp() throws SQLException;

    //根据雇员编号查询雇员信息
    public Emp queryEmpByEmpno(int empno) throws SQLException;
    //根据输入的年份以及薪资，求符合条件的雇员信息
    public List<Emp> queryEmpsByYearWithSal(int year1 , double sal1) throws SQLException;
    //根据输入的工作地点和职位，求符合条件的雇员信息
    public List<Emp> queryEmpsByJobWithLoc(String job1,String loc1) throws SQLException;

    // 增删改
    public int insertEmp(Emp emp) throws SQLException;

    //修改
    public int updateEmp(Emp emp) throws SQLException;

    //删除
    public int deleteEmp(int empno) throws SQLException;


}
