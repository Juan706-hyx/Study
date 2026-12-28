package com.yjxxt.test;


import com.yjxxt.pojo.Emp;
import java.util.Date;
import com.yjxxt.mapper.EmpMapper2;
import com.yjxxt.mapper.impl.EmpMapperImpl2;

import java.sql.SQLException;

public class EmpTest2 {
    public static void main(String[] args) throws SQLException {
        EmpMapper2 mapper2 = new EmpMapperImpl2();
//        mapper2.findAllEmp().forEach(System.out::println);
//        System.out.println(mapper2.findEmpByEmpno(7788));
//        mapper2.findEmpBySalAndDeptno(1200,20).forEach(System.out::println);
//        System.out.println(mapper2.findEmpCount());
        Emp emp = new Emp(1111,"张三","manager",new Date(),5000.0,10);
        int i = mapper2.insertEmp(emp);
        if (i > 0)
            System.out.println("添加成功");
        else
            System.out.println("添加失败");
    }
}
