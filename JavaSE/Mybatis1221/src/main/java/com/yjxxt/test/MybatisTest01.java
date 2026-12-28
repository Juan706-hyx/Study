package com.yjxxt.test;

import com.yjxxt.domain.Emp;
import com.yjxxt.mapper.EmpMapper;
import com.yjxxt.util.MybatisUtil;
import org.apache.ibatis.session.SqlSession;
import org.junit.Test;

import java.util.List;

public class MybatisTest01 {

    @Test
    public void test01(){

        //获取SQLSession对象
        SqlSession sqlSession = MybatisUtil.getSqlSession();
        //获取映射器
        EmpMapper mapper = sqlSession.getMapper(EmpMapper.class);
        //在通过映射器执行方法，获取结果
        List<Emp> emps = mapper.selectAll();
        emps.forEach(System.out::println);
        sqlSession.close();
    }

    @Test
    public void test02(){

        //获取SQLSession对象
        SqlSession sqlSession = MybatisUtil.getSqlSession();
        //获取映射器
        EmpMapper mapper = sqlSession.getMapper(EmpMapper.class);
        System.out.println(mapper.queryEmpByEmpno(7788));
        sqlSession.close();
    }
}
