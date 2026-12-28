package com.yjxxt.test1;

public class Test3 {
    public static void main(String[] args) {
        char[] chars = {'我','是','中','国','人','，','我','爱','中','国'};
        String str1 = new String(chars);
        String str2 = new String(str1.getBytes());

        System.out.println(str1+"-"+str2);
        System.out.println(str1 == str2);
        System.out.println("字符串长度为："+str1.length());
        System.out.println("第5个字符是："+str1.charAt(4));
        System.out.println("中国两个字第1次出现的位置是："+str1.indexOf("中国"));            //从左往右查找
        System.out.println("中国两个字最后1次出现的位置是："+str1.lastIndexOf("中国"));   //从右往左查找
        System.out.println("字符串以‘我’字开始吗？"+str1.startsWith("我"));
        System.out.println("字会串中包含'中国人'这个子串吗？"+ str1.contains("中国人"));

        //将字符串转变成字符数组
        char[] chars2 = str2.toCharArray();
        for (char c : chars2) {
            System.out.print(c);
        }
        System.out.println();
        //将字符串根据分隔符拆分成一个字符串数组
        String[] strs = str2.split("，");
        for (String str : strs) {
            System.out.print(str);
        }
        System.out.println();

        String s1 = "     我是中国人，     我爱中国     ";
        System.out.println(s1.trim().length()+"-"+s1.trim());
        System.out.println(s1.replace(" ","").replace("中国","美国"));
        System.out.println("截取子串："+str1.substring(2,5));
        System.out.println("字符串拼接："+str1.concat("，我讨厌日本"));
        System.out.println("abc".equals("ABC")+","+"abc".equalsIgnoreCase("ABC"));

    }
}
