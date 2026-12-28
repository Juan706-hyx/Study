package com.yjxxt.test1;

import com.yjxxt.Author;
import com.yjxxt.AuthorUtil;

import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;

public class Test6 {
    public static void main(String[] args) {
        Optional<Author> optional1 = getAuthor1(1);
        optional1.ifPresent(author -> System.out.println("姓名为：" + author.getName()));   //如果不是空的Optional才执行

        Optional<Author> optional2 = getAuthor2(1);
        if(optional2.isPresent()){                        //判断是不是空的Optional
            Author author = optional2.get();              //获取optional中包裹的对象,前提是这个对象一定要存在
            System.out.println("姓名为：" + author.getName());
        }
    }

    public static Optional<Author> getAuthor2(Integer id){
        List<Author> authors = AuthorUtil.getAuthors();
        Author result = null;     //找到的那个作者
        for (Author author : authors) {
            if(author.getId().equals(id)){
                return Optional.of(author);        //author不能为null
            }
        }
        return Optional.empty();                  //返回空的optional
    }

    public static Optional<Author> getAuthor1(Integer id){
        List<Author> authors = AuthorUtil.getAuthors();
        Author result = null;     //找到的那个作者
        for (Author author : authors) {
            if(author.getId().equals(id)){
                result = author;
                break;
            }
        }
        return Optional.ofNullable(result);      //result可以为null
    }
}
