package com.yjxxt.mapper;

import com.yjxxt.pojo.Emp;

import java.sql.SQLException;
import java.util.List;

public interface EmpMapper2 {

    //查询Emp表所有信息
    public List<Emp> findAllEmp() throws SQLException;

    //根据雇员编号来查询雇员信息
    public Emp findEmpByEmpno(int empno1) throws SQLException;

    // 根据输入的薪资和部门号，求符合条件的雇员信息
    public List<Emp> findEmpBySalAndDeptno(double sal1, int deptno1) throws SQLException;

    // 查询20部门的人数
    public Long findEmpCount() throws SQLException;

    int insertEmp(Emp emp) throws SQLException;
}
