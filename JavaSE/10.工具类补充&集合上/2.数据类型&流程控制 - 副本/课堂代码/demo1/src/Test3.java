public class Test3 {
    public static void main(String[] args) {
        System.out.print("我是\"中国人\"\t");
        System.out.print("我爱中国");
        char c = '\'';
        String path = "D:\\Program Files\\JetBrains\\IntelliJ IDEA 2022.1.2\\workspace\\demo1\\src";

        int age1 = 10;
        long age2 = 20;        //自动类型转换
        double price = 20;

        age1 = (int)(age1 + 1.5);    //自动类型转换和强制类型转换

        System.out.println("price:"+price+",age1:"+age1);
    }
}
