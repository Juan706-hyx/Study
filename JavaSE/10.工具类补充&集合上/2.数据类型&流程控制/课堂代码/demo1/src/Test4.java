import java.util.Scanner;

public class Test4 {
    public static void main(String[] args) {
        //定义扫描器变量
        Scanner input = new Scanner(System.in);
        //获取键盘输入的整数值
        System.out.print("请输入你的年龄:");
        int age = input.nextInt();
        System.out.print("请输入你的成绩:");
        double score = input.nextDouble();

        System.out.println("你的年龄是："+age+",你的成绩是："+score);
    }
}
