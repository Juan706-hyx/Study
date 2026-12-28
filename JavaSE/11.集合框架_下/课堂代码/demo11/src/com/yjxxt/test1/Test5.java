package com.yjxxt.test1;

import java.util.*;

public class Test5 {
    public static void main(String[] args) {
        //test1();
        test2();
    }

    public static void test2() {
        //Map<Product, Double> map = new TreeMap<Product, Double>();
        Map<Product, Double> map = new TreeMap<Product, Double>(new Comparator<Product>() {
                                                                    @Override
                                                                    public int compare(Product before, Product after) {
                                                                        if(before.getPrice() > after.getPrice()){
                                                                            return  1;
                                                                        }else if(before.getPrice() < after.getPrice()){
                                                                            return -1;
                                                                        }else{
                                                                            return 0;
                                                                        }
                                                                    }
                                                                });
        map.put(new Product("1", "电视机", 8000.0, 80), 8000.0);
        map.put(new Product("2", "电冰箱", 10000.0, 100), 10000.0);
        map.put(new Product("3", "洗衣机", 5000.0, 50), 5000.0);
        map.put(new Product("4", "电饭煲", 600.0, 6), 600.0);

        for (Map.Entry<Product, Double> entry : map.entrySet()) {
            System.out.println("键为："+entry.getKey()+",对应的值为："+entry.getValue());
        }
    }
    public static void test1() {
        Map<String, Product> map = new TreeMap<String, Product>();
        map.put("1", new Product("1", "电视机", 8000.0, 80));
        map.put("30", new Product("30", "电冰箱", 10000.0, 100));
        map.put("2", new Product("2", "洗衣机", 5000.0, 50));
        map.put("40", new Product("40", "电饭煲", 600.0, 6));

        for (Map.Entry<String, Product> entry : map.entrySet()) {
            System.out.println("键为："+entry.getKey()+",对应的值为："+entry.getValue());
        }
    }
}
