public class Test3 {
    public static void main(String[] args) {
        //调用方法
        printTriangle(10);
    }
    //定义方法
    public static void printTriangle(int rows){
        //外层循环控制行数
        for (int i = 1; i <= rows ; i++) {
            //先输出一行的空格
            for (int j = 1; j <= rows-i ; j++) {
                System.out.print(" ");
            }
            //再输出一行的*
            for (int j = 1; j <= 2*i-1 ; j++) {
                System.out.print("*");
            }
            //输出换行符
            System.out.print("\n");
        }
    }
}
