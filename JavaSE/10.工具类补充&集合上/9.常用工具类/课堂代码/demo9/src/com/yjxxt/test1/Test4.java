package com.yjxxt.test1;

public class Test4 {
    public static void main(String[] args) {
        StringBuffer sb = new StringBuffer("我是中国人，我爱中国");
        sb.append("，我讨厌日本");
        sb.insert(10,"，我是日本人");
        sb.delete(11,17);
        sb.deleteCharAt(6);
        sb.replace(2,4,"美国");
        sb.reverse().reverse();
        sb.setLength(10);

        System.out.println(sb);
    }
}
