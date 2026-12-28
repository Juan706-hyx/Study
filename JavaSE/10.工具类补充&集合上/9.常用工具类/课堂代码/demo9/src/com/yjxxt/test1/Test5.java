package com.yjxxt.test1;

import java.text.SimpleDateFormat;
import java.util.Date;

public class Test5 {
    public static void main(String[] args) throws Exception {
        long millis = System.currentTimeMillis();
        System.out.println(millis);

        Date now = new Date();
        Date date = new Date(796204629608l);

        System.out.println(now.toLocaleString()+","+date.toLocaleString());
        System.out.println(date.before(now)+","+date.after(now)+","+date.equals(now)+","+now.getTime());

        //将日期类型转变成字符串
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy年MM月dd日HH时mm分ss秒");
        System.out.println("此时时间为："+sdf.format(now));

        //将字符串转变成日期类型
        String str = "2008年08月08日20时08分08秒";
        Date olimpic = sdf.parse(str);
        System.out.println(olimpic.toLocaleString());

    }
}
