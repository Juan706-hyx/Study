package com.yjxxt.test1;

public class Test1 {
    public static void main(String[] args) {
        //将基本数据类型转变成包装类型
        Integer i1 = new Integer(10);
        Integer j1 = Integer.valueOf(20);
        Character c1 = Character.valueOf('男');
        Short s1 = 11;    //自动装箱
        System.out.println(i1+","+j1+","+c1);

        //将包装类型转变成基本数据类型
        int i = i1.intValue();
        int j = j1.intValue();
        char c = c1.charValue();
        short s2 = s1;    //自动拆箱

        //将字符串类型转变成包装类型
        Integer i2 = new Integer("10");
        Integer j2 = Integer.valueOf("20");
        Boolean b2 = Boolean.valueOf("true");
        System.out.println(i2+","+j2+","+b2);

        //将包装类型转变成字符串类型
        String i2Str = i2.toString();
        String j2Str = j2.toString();
        String b2Str = b2.toString();

        //字符串转变成基本数据类型
        double score = Double.parseDouble("128.5");
        boolean ok =  Boolean.parseBoolean("true");

        //基本数据类型转变成字符串
        String str1 = String.valueOf(123.45);
        String str2 = Character.valueOf('女').toString();
        String str3 = Float.toString(123.4f);
        String str4 = 56.8+"";
    }
}
