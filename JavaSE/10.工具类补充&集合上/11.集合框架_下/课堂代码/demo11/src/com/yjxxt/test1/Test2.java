package com.yjxxt.test1;

import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;
import java.util.Vector;

public class Test2 {
    public static void main(String[] args) {
        Vector<Product> productList = new Vector<>();
        productList.add(new Product("1","电视机",8000.0,80));
        productList.add(new Product("2","电冰箱",10000.0,100));
        productList.add(new Product("3","洗衣机",5000.0,50));
        productList.add(new Product("4","电饭煲",600.0,6));

        Enumeration<Product> enumeration = productList.elements();
        while (enumeration.hasMoreElements()){
            Product product = enumeration.nextElement();
            System.out.println(product);
        }
    }
}
