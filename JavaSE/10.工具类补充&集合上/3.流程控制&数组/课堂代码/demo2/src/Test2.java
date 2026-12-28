public class Test2 {
    public static void main(String[] args) {
        //外层循环控制行数
        for (int i = 1; i <= 5 ; i++) {
            //内层循环输出一行的空格
            for (int j = 1; j <= 5-i ; j++) {
                System.out.print(" ");
            }
            //内层循环输出一行的*
            for (int j = 1; j <= 8 ; j++) {
                System.out.print("*");
            }
            //输出换行符
            System.out.print("\n");
        }
    }
}
