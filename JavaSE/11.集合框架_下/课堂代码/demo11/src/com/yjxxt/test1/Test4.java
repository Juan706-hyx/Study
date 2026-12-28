package com.yjxxt.test1;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class Test4 {
    public static void main(String[] args) {
        //test1();
        test2();
    }
    public static void test2(){
        Map<Product,Double> map = new HashMap<Product,Double>();
        map.put(new Product("1","电视机",8000.0,80),8000.0);
        map.put(new Product("2","电冰箱",10000.0,100),10000.0);
        map.put(new Product("3","洗衣机",5000.0,50),5000.0);
        map.put(new Product("4","电饭煲",600.0,6),600.0);

        map.put(new Product("4","电饭煲",600.0,6),800.0);

        for (Map.Entry<Product, Double> entry : map.entrySet()) {
            System.out.println("键为："+entry.getKey()+",值为："+entry.getValue());
        }

        System.out.println("电饭煲的价格是："+map.get(new Product("4","电饭煲",600.0,6)));
    }
    public static void test1(){
        Map<String,Product> map = new HashMap<String,Product>();
        map.put("1",new Product("1","电视机",8000.0,80));
        map.put("2",new Product("2","电冰箱",10000.0,100));
        map.put("3",new Product("3","洗衣机",5000.0,50));
        map.put("4",new Product("4","电饭煲",600.0,6));

        System.out.println("3号商品是："+map.get("3"));
        System.out.println("map中存在3号商品吗？"+map.containsKey("3"));
        System.out.println("map中存在洗衣机商品对象吗？"+map.containsValue(new Product("3","洗衣机",5000.0,50)));

        map.put("4",new Product("5","电脑",8000.0,8));    //修改键值对
        map.remove("4");                                                  //删除键值对

        //输出所有的值
        Collection<Product> values = map.values();
        for (Product value : values) {
            System.out.println(value);
        }
        //输出所有的键
        Set<String> keys = map.keySet();
        for (String key : keys) {
            System.out.println(key);
        }
        //输出键对应的值
        Set<String> keySet = map.keySet();
        for (String key : keySet) {
            System.out.println("键为："+key+",对应的值为："+map.get(key));
        }

        Set<Map.Entry<String, Product>> entries = map.entrySet();
        for (Map.Entry<String, Product> entry : entries) {
            System.out.println("键为："+entry.getKey()+",对应的值为："+entry.getValue());
        }
    }
}
