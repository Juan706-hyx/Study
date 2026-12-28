package com.yjxxt.test1;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.util.stream.Stream;

public class Test2 {
    public static void main(String[] args) {
        /*List<String> list = Arrays.asList("张三","李四","王五","赵六","陈七");
        list.stream()
            .forEach(s -> System.out.print(s + " "));*/

        /*String[] names = {"张三","李四","王五","赵六","陈七"};
        //Stream<String> stream = Arrays.stream(names);
        Stream<String> stream = Stream.of(names);
        stream.forEach(s -> System.out.print(s + " "));*/

        Map<String,Integer> map = new HashMap<>();
        map.put("蜡笔小新",19);
        map.put("黑子",17);
        map.put("日向翔阳",16);

        Stream<Map.Entry<String, Integer>> stream = map.entrySet().stream();
        stream.forEach(entry -> System.out.println(entry.getKey() + ":" +entry.getValue()));
    }
}
