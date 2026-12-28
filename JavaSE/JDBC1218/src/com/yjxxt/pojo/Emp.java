package com.yjxxt.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
//使用lombok来简化实体类
//实体类Emp对应数据库的实体表 EMP表
@Data
@AllArgsConstructor  // 生成全参构造
@NoArgsConstructor  // 生成无参构造
public class Emp {
    private  int empno;
    private String ename;
    private String job;
    private Date hiredate;
    private double sal;
    private int deptno;
}
