package com.yjxxt.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Emp implements Serializable {
    private int empno;
    private String ename;
    private String job;
    private Date hiredate;
    private double sal;
    private int deptno;
}
