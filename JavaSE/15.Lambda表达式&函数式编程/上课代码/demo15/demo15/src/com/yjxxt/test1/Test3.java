package com.yjxxt.test1;

import com.yjxxt.Author;
import com.yjxxt.AuthorUtil;
import com.yjxxt.Book;

import java.util.Comparator;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;

public class Test3 {
    private static List<Author> authors = AuthorUtil.getAuthors();

    public static void main(String[] args) {
        test3();
    }
    public static void test1(){
        authors.stream()
                //.filter(author -> author.getName().length() > 1)
                .distinct()
                .sorted((before, after) -> after.getAge() - before.getAge())
                .limit(2)
                .skip(1)
                .forEach(author -> System.out.println(author));
    }

    public static void test2(){
        authors.stream()
                .distinct()
                .map(author -> author.getName())          //将流中的元素由author对象类型转变成String类型，数量关系是一对一的关系
                .forEach(name -> System.out.println(name));
    }
    public static void test3(){
        authors.stream()
                .distinct()
                .flatMap(author -> author.getBooks().stream())      //将集合中的元素提取出来放在流中
                /*.flatMap(new Function<Author, Stream<Book>>() {
                    @Override
                    public Stream<Book> apply(Author author) {
                        return author.getBooks().stream();
                    }
                })*/
                .distinct()
                .flatMap(book -> Stream.of(book.getCategory().split(","))) //将数组中的元素提取出来放在流中
                .distinct()
                .forEach(name -> System.out.println(name));
    }
}
