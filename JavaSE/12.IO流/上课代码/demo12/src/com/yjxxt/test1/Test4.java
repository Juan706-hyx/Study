package com.yjxxt.test1;

import java.io.*;

public class Test4 {
    public static void main(String[] args) throws Exception{
        FileInputStream fis = new FileInputStream("src\\com\\yjxxt\\readMe.txt");
        //将字节输入流转变成字符输入流
        InputStreamReader isr = new InputStreamReader(fis);
        BufferedReader br = new BufferedReader(isr);
        String line = null;
        while ((line = br.readLine()) != null){
            System.out.println(line);
        }

        FileOutputStream fos = new FileOutputStream("src\\com\\yjxxt\\readMe.txt",true);
        //将字节输出流转变成字符输出流
        OutputStreamWriter osw = new OutputStreamWriter(fos);
        BufferedWriter bw = new BufferedWriter(osw);
        bw.write("我是美国人，我也爱中国");
        bw.newLine();

        br.close();
        bw.close();
    }
}
