package com.yjxxt.test1;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class Test1 {
    private static List<Product> productList = new ArrayList<Product>();

    public Test1() {
        productList.add(new Product("1","电视机",8000.0,80));
        productList.add(new Product("2","电冰箱",10000.0,100));
        productList.add(new Product("3","洗衣机",5000.0,50));
        productList.add(new Product("4","电饭煲",600.0,6));
    }

    public static void main(String[] args) {
        new Test1().test3();
    }
    public static void test3(){
        ListIterator<Product> iterator = productList.listIterator();
        while (iterator.hasNext()){
            Product product = iterator.next();
            if("4".equals(product.getId())){
                //iterator.set(new Product("5","电脑",8000.0,8));                    //修改当前遍历的元素
                iterator.add(new Product("5","电脑",8000.0,8));  //将对象插入到当前遍历的元素之前
            }
        }
        for(Iterator<Product> iter = productList.iterator();iter.hasNext();){
            Product product = iter.next();
            System.out.println(product);
        }
    }
    public static void test2(){
        for (Product product : productList) {
            System.out.println(product);
            if("4".equals(product.getId())){
                productList.remove(product);    //出错
            }
        }
    }
    public static void test1(){
        Iterator<Product> iterator = productList.iterator();
        while (iterator.hasNext()){
            Product product = iterator.next();
            System.out.println(product);
            if("4".equals(product.getId())){
                iterator.remove();            //正常
            }
        }
        System.out.println("====================");
        for(Iterator<Product> iter = productList.iterator();iter.hasNext();){
            Product product = iter.next();
            System.out.println(product);
        }
    }
}
