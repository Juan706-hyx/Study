import java.util.Scanner;

public class Test5 {
    public static void main(String[] args) {
        System.out.print("请输入一个整数：");
        Scanner input = new Scanner(System.in);
        int num = input.nextInt();

        int baiWei = num / 100;
        int shiWei = num % 100 / 10;
        int geWei = num % 10;

        System.out.println("百位数是："+baiWei+",十位数为："+shiWei+",个位数为："+geWei);
        System.out.println(10/3.0);
    }
}
