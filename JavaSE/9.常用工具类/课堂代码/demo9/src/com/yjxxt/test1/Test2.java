package com.yjxxt.test1;

public class Test2 {
    public static void main(String[] args) {
        String str1 = "优极限";
        String str2 = new String("优极限");

        System.out.println(str1.equals(str2));
        System.out.println(str1 == str2);

        String str3 = "JAVA";
        str3 = str3 + "基础";
        System.out.println(str3);
    }
}
