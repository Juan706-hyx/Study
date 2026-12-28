package com.yjxxt.test1;

import java.util.*;

public class Test6 {
    public static void main(String[] args) {
        test2();
    }

    public static void test2(){
        List<Product> productList = new ArrayList<>();
        productList.add(new Product("1", "电视机", 8000.0, 80));
        productList.add(new Product("30", "电冰箱", 10000.0, 100));
        productList.add(new Product("2", "洗衣机", 5000.0, 50));
        productList.add(new Product("40", "电饭煲", 600.0, 6));

        //Collections.sort(productList);
        Collections.sort(productList,new Comparator<Product>() {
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
        //Collections.shuffle(productList);
        //Collections.reverse(productList);
        Collections.fill(productList,new Product("50", "电脑", 8000.0, 8));

        for (Product product : productList) {
            System.out.println(product);
        }
    }
    public static void test1(){
        Hashtable<String, Product> table = new Hashtable<String, Product>();
        table.put("1", new Product("1", "电视机", 8000.0, 80));
        table.put("30", new Product("30", "电冰箱", 10000.0, 100));
        table.put("2", new Product("2", "洗衣机", 5000.0, 50));
        table.put("40", new Product("40", "电饭煲", 600.0, 6));

        Enumeration<String> keys = table.keys();
        while (keys.hasMoreElements()){
            String key = keys.nextElement();
            System.out.println("键为："+key+",值为："+table.get(key));
        }
    }
}
