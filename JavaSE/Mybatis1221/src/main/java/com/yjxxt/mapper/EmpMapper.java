package com.yjxxt.mapper;

import com.yjxxt.domain.Emp;
import org.apache.ibatis.annotations.Param;

import java.util.List;

//mapper层对外暴露的服务接口
public interface EmpMapper {

    //查询所有
    public List<Emp> selectAll();

    //根据雇员编号查询雇员信息
    public Emp queryEmpByEmpno(int empno1);

    public List<Emp> queryEmpsByJobAndSal(@Param("job2") String job1, @Param("sal1") Double sal1);

    public int insertEmp(Emp emp);

    public int deleteEmp(int empno);
}
