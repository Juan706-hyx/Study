package com.yjxxt.test1;

import java.util.Objects;
import java.util.Random;

public class Product implements Comparable<Product>{
    private String id;
    private String name;
    private double price;
    private int stock;

    @Override
    public int compareTo(Product o) {
        if(this.price > o.price){
           return  -1;
        }else if(this.price < o.price){
            return 1;
        }else{
            return 0;
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Product product = (Product) o;
        return Double.compare(product.price, price) == 0 && stock == product.stock && id.equals(product.id) && name.equals(product.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, price, stock);
    }

    @Override
    public String toString() {
        return "Product{" +
                "商品ID='" + id + '\'' +
                ", 名称='" + name + '\'' +
                ", 价格=" + price +
                ", 库存=" + stock +
                '}';
    }

    public Product() {
    }
    public Product(String id, String name, double price, int stock) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }


    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }
}
