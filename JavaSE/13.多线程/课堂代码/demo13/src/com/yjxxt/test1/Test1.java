package com.yjxxt.test1;

import java.io.*;

public class Test1 {
    public static void main(String[] args) throws Exception{
        FileInputStream fis = new FileInputStream("src/com/yjxxt/readMe.txt");
        InputStreamReader isr = new InputStreamReader(fis,"gb18030");    //将字节输入流转变成字符输入流
        BufferedReader br = new BufferedReader(isr);
        String line = null;
        while((line = br.readLine()) != null){
            System.out.println(line);
        }

        FileOutputStream fos = new FileOutputStream("src/com/yjxxt/readMe.txt",true);
        OutputStreamWriter osw = new OutputStreamWriter(fos,"gb18030");  //将字节输出流转变成字符输出流
        BufferedWriter bw = new BufferedWriter(osw);
        bw.write("我是中国人，我爱我的祖国");

        bw.close();
        br.close();
    }
}
