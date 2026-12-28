import java.util.Scanner;

public class Test7 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("请输入第一个学生的成绩：");
        double num1 = input.nextDouble();
        System.out.print("请输入第二个学生的成绩：");
        double num2 = input.nextDouble();
        System.out.print("请输入第三个学生的成绩：");
        double num3 = input.nextDouble();

        double avg = (num1 + num2 + num3) / 3;
        System.out.println("学生的平均分是："+avg);

    }
}
