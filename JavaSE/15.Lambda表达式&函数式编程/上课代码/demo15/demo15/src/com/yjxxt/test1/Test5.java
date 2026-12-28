package com.yjxxt.test1;

import com.yjxxt.Author;
import com.yjxxt.AuthorUtil;
import com.yjxxt.Book;

import java.util.*;
import java.util.function.BinaryOperator;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class Test5 {
    private static List<Author> authors = AuthorUtil.getAuthors();

    public static void main(String[] args) {
        test3();
    }

    public static  void test4(){
        Optional<Integer> optional = authors.stream()
                                            .distinct()
                                            .map(author -> author.getAge())
                                            .reduce((result, age) -> result + age);
                                            /*.reduce(new BinaryOperator<Integer>() {
                                                            @Override
                                                            public Integer apply(Integer result, Integer age) {
                                                                return result + age;
                                                            }
                                                        });*/
        System.out.println("年龄和为："+optional.get());
    }
    public static  void test3(){
        Integer sum = authors.stream()
                            .distinct()
                            .map(author -> author.getAge())
                            .reduce(0, (result, age) -> result + age);
                            /*.reduce(0, new BinaryOperator<Integer>() {
                                @Override
                                public Integer apply(Integer result, Integer age) {
                                    return result + age;
                                }
                            });*/
        System.out.println("年龄和为："+sum);
    }

    public static  void test2(){
        Optional<Book> optional = authors.stream()
                                        .distinct()
                                        .flatMap(author -> author.getBooks().stream())
                                        .distinct()
                                        .filter(book -> book.getScore() >= 60)
                                        //.findAny();
                                        .sorted((before,after) -> after.getScore() - before.getScore())
                                        .findFirst();

        System.out.println("书籍为："+optional.get());
    }
    public static  void test1(){
        boolean result = authors.stream()
                                .distinct()
                                //.anyMatch(author -> author.getAge() > 29);
                                //.allMatch(author -> author.getAge() >= 10);
                                .noneMatch(author -> author.getAge() >= 100);
        System.out.println("结果为："+result);
    }


}
