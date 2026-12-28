package com.yjxxt.test1;

import java.io.*;

public class Test1 {
    public static void main(String[] args) throws Exception {
        test3();
    }
    public static void test3() throws Exception{
        File source = new File("src\\com\\yjxxt\\叛逆的鲁鲁修.pptx");
        File dest = new File("src\\com\\yjxxt\\叛逆的鲁鲁修_bak.pptx");

        InputStream is = new FileInputStream(source);
        BufferedInputStream bis = new BufferedInputStream(is);

        OutputStream os = new FileOutputStream(dest);
        BufferedOutputStream bos = new BufferedOutputStream(os);

        byte[] bytes = new byte[1024];
        int length = 0;                         //实际读取到的字节数
        while ((length = bis.read(bytes)) != -1){
             bos.write(bytes,0,length);     //将实际读取到的字节写入到输出流
        }

        bis.close();
        bos.close();
    }

    public static void test2() throws Exception{
        File source = new File("src\\com\\yjxxt\\readMe.txt");
        InputStream is = new FileInputStream(source);
        //byte[] bytes = new byte[(int)source.length()];
        byte[] bytes = new byte[is.available()];
        int length = is.read(bytes);
        String content = new String(bytes);
        System.out.println("读取到的字节数为："+length+",内容为："+content);

        is.close();
    }
    public static void test1() throws Exception{
        File dest = new File("src\\com\\yjxxt\\readMe.txt");
        OutputStream os = new FileOutputStream(dest,true);
        os.write("我是中国人，我爱中国\r\n".getBytes());

        os.close();
    }
}
