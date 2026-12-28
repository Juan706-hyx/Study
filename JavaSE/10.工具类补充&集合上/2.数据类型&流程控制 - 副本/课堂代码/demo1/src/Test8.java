import java.util.Scanner;

public class Test8 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("请输入你的年龄：");
        int age = input.nextInt();
        System.out.print("请输入你的工资：");
        double sal = input.nextDouble();

        /*if(age >= 18 && ++sal >= 10000){
            System.out.println("你可以成家了");
        }else{
            System.out.println("你不可以成家");
        }*/
        System.out.println((age >= 18 && ++sal >= 10000) ? "你可以成家了" : "你不可以成家");

        System.out.println("年龄为："+age+",工资为："+sal);
    }
}
