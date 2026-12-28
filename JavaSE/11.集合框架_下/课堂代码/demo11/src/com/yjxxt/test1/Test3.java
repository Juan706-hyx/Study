package com.yjxxt.test1;

import java.util.*;

public class Test3 {
    public static void main(String[] args) {
        test1();
    }

    public static void test1(){
        /*Set<String> set = new HashSet<>();
        set.add("张三");
        set.add("李四");
        set.add("王五");
        set.add("赵六");
        set.add("张三");

        for (String name : set) {
            System.out.print(name+" ");
        }*/

        //Set<Product> set = new HashSet<Product>();
        //Set<Product> set = new LinkedHashSet<>();
        Set<Product> set = new TreeSet<>(new Comparator<Product>() {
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
        /*Product pro1 = new Product("1","电视机",8000.0,80);
        Product pro2 = new Product("2","电冰箱",10000.0,100);
        Product pro3 = new Product("3","洗衣机",5000.0,50);
        Product pro4 = new Product("4","电饭煲",600.0,6);
        set.add(pro1);
        set.add(pro2);
        set.add(pro3);
        set.add(pro4);
        set.add(pro2);*/
        set.add(new Product("1","电视机",8000.0,80));
        set.add(new Product("2","电冰箱",10000.0,100));
        set.add(new Product("3","洗衣机",5000.0,50));
        set.add(new Product("4","电饭煲",600.0,6));
        set.add(new Product("2","电冰箱",10000.0,100));

        for (Product product : set) {
            System.out.println(product);
        }
    }
}
