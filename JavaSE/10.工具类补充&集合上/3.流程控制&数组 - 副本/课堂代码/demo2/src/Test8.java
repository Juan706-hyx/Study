import java.util.Scanner;

public class Test8 {
    public static void main(String[] args) {
        //准备扫描器
        Scanner input = new Scanner(System.in);
        //定义数组
        double[] scores = new double[10];

        //给每个元素赋值
        for (int i = 0; i < scores.length; i++) {
            System.out.print("请输入第"+(i+1)+"个学生的成绩：");
            scores[i] = input.nextDouble();
        }

        //输出每个学生的成绩,并计算总分
        double total = 0.0;     //总分
        for (int i = 0; i < scores.length; i++) {
            total = total + scores[i];
            System.out.print(scores[i]+ " ");
        }

        System.out.println("\n总分为："+total+",平均分为："+(total/scores.length));
    }
}
