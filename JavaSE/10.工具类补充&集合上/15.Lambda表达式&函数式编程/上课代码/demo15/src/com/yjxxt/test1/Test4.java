package com.yjxxt.test1;

import com.yjxxt.Author;
import com.yjxxt.AuthorUtil;
import com.yjxxt.Book;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Test4 {
    private static List<Author> authors = AuthorUtil.getAuthors();

    public static void main(String[] args) {
        test2();
    }
    public static  void test4(){
        Map<String, List<Book>> map = authors.stream()
                                             .distinct()
                                             .collect(Collectors.toMap(author -> author.getName(), author -> author.getBooks()));
                                             /*.collect(Collectors.toMap(new Function<Author, String>() {
                                                                          @Override
                                                                          public String apply(Author author) {
                                                                              return author.getName();
                                                                          }
                                                                       },
                                                                       new Function<Author, List<Book>>() {
                                                                            @Override
                                                                            public List<Book> apply(Author author) {
                                                                                return author.getBooks();
                                                                            }
                                                                        }));*/

        for (Map.Entry<String, List<Book>> entry : map.entrySet()) {
            System.out.println("键名为："+entry.getKey()+",值为："+entry.getValue());
        }
    }
    public static  void test3(){
        Collection<String> collection = authors.stream()
                                               .distinct()
                                               .map(author -> author.getName())
                                               //.collect(Collectors.toList());   //将Stream流转变成List集合
                                               .collect(Collectors.toSet());      //将Stream流转变成Set集合

        for (Iterator<String> iterator = collection.iterator(); iterator.hasNext();){
            System.out.print(iterator.next()+" ");
        }
    }

    public static  void test1(){
        long count = authors.stream()
                .distinct()
                .count();
        System.out.println("流中的对象个数为："+count);
    }
    public static  void test2(){
        Optional<Integer> optional = authors.stream()
                                            .distinct()
                                            .flatMap(author -> author.getBooks().stream())
                                            .distinct()
                                            .map(book -> book.getScore())
                                            .min((before, after) -> before - after);
        System.out.println("结果为："+optional.get());
    }


}
