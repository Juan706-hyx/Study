import java.util.Scanner;

public class Test10 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        /*System.out.print("请输入你的成绩：");
        double score = input.nextDouble();

        if(score > 100){
            System.out.println("成绩不正确");
        }else if(score >= 90){
            System.out.println("优秀等级");
        }else if(score >= 70){
            System.out.println("良好等级");
        }else if(score >= 60){
            System.out.println("及格等级");
        }else{
            System.out.println("不及格等级");
        }*/

        System.out.print("请输入你的成绩等级：");
        String grade = input.next();
        switch (grade){
            case "优秀":
                System.out.println("你的成绩区间是：[90,100]");
                break;
            case "良好":
                System.out.println("你的成绩区间是：[70,90)");
                break;
            case "及格":
                System.out.println("你的成绩区间是：[60,70)");
                break;
            case "不及格":
                System.out.println("你的成绩区间是：[0,60)");
                break;
            default:
                System.out.println("您输入的成绩等级不正确");
                break;
        }


    }
}
