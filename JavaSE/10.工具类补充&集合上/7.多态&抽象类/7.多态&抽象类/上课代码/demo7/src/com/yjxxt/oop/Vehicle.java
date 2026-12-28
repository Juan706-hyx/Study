package com.yjxxt.oop;

public class Vehicle {
    private String brand;
    private String color;

    public Vehicle() {
        System.out.println("交通工具类的无参构造执行了....");
    }

    public Vehicle(String brand, String color) {
        this.brand = brand;
        this.color = color;
        System.out.println("交通工具类的带参构造执行了....");
    }

    public void displayInfo(){
        System.out.println("品牌为："+this.brand+",颜色为："+this.color);
    }
    public void startEngine(){
        System.out.println("启动交通工具的引擎");
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }
}
