package com.yjxxt.test2;

public class Test {
    public static void main(String[] args) {
        Grade grade = new Grade("一年级",500);
        Grade.Master master = grade.new Master("张三丰",'男',20);
        grade.setMaster(master);

        grade.show();
        master.showInfo();
    }
}
