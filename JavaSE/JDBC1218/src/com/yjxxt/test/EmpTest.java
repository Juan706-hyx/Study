package com.yjxxt.test;

import com.yjxxt.mapper.EmpMapper;
import com.yjxxt.mapper.impl.EmpMapperImpl;
import com.yjxxt.pojo.Emp;

import java.sql.SQLException;
import java.util.Date;
import java.util.List;

//测试类，用于测试EmpMapperImpl类中的方法
public class EmpTest {
    public static void main(String[] args) throws SQLException {
        EmpMapper mapper  = new EmpMapperImpl();
//        List<Emp> emps = mapper.queryAllEmp();
//        emps.forEach(System.out::println);

//        System.out.println(mapper.queryEmpByEmpno(7788));
//        mapper.queryEmpsByYearWithSal(1981,1300).forEach(System.out::println);
//        mapper.queryEmpsByJobWithLoc("CLERK","DALLAS").forEach(System.out::println);
//        mapper.insertEmp()
//        Emp emp = new Emp(8892,"TEST2","CLERK",new Date(),1000,30);
//        int i = mapper.insertEmp(emp);
//        Emp emp = new Emp(8892,"刘德华","manager",new Date(),5555,20);
//        int i = mapper.updateEmp(emp);
        int i = mapper.deleteEmp(8897);
        if(i >0){
            System.out.println("更新成功");
        }else{
            System.out.println("更新失败");
        }

    }
}
