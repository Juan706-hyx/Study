package com.yjxxt.oop;

public class Car extends Vehicle{
    private int doors;

    public Car() {
        super();
        System.out.println("汽车类的无参构造执行了....");
    }
    public Car(String brand, String color, int doors) {
        super(brand,color);   //调用父类的构造方法，把从父类继承下来的私有属性的值设置好
        this.doors = doors;
        System.out.println("汽车类的带参构造执行了....");
    }

    public void show(){
        System.out.println("小汽车的品牌是："+this.getBrand()+",颜色是："+this.getColor()+",车门数为："+this.doors);
    }

    public int getDoors() {
        return doors;
    }

    public void setDoors(int doors) {
        this.doors = doors;
    }
}
