package com.yjxxt.test1;

import java.io.*;

public class Test2 {
    public static void main(String[] args) throws Exception {
        test2();
    }
    public static void test2() throws Exception{
        BufferedWriter bw = new BufferedWriter(new FileWriter("src\\com\\yjxxt\\readMe.txt",true));
        bw.write("我是中国人，我爱中国");
        bw.newLine();   //输出与操作系统相关的换行符
        bw.flush();     //将缓冲区中的数据推送到目标设备

        //利用输入流读取数据
        BufferedReader br  = new BufferedReader(new FileReader("src\\com\\yjxxt\\readMe.txt"));
        String line = null;
        while ((line = br.readLine()) != null){
            System.out.println(line);
        }

        bw.close();
        br.close();
    }
    public static void test1() throws Exception{
        Writer writer = new FileWriter("src\\com\\yjxxt\\readMe.txt",true);
        BufferedWriter bw = new BufferedWriter(writer);
        bw.write("我是中国人，我爱中国\r\n");
        bw.flush();     //将缓冲区中的数据推送到目标设备

        //利用输入流读取数据
        Reader reader = new FileReader("src\\com\\yjxxt\\readMe.txt");
        BufferedReader br  = new BufferedReader(reader);
        char[] chars = new char[10];
        int length = 0;
        StringBuffer sb = new StringBuffer();
        while ((length = br.read(chars)) != -1){
            sb.append(new String(chars,0,length));
        }
        System.out.println(sb);

        bw.close();
        br.close();
    }
}
