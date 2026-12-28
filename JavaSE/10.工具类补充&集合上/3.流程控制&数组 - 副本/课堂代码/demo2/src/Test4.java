public class Test4 {
    public static void main(String[] args) {
        int result = sum(100);     //调用方法时要定义变量接收返回值
        System.out.println("方法返回的结果是："+result);
    }

    public static int sum(int num){
        int total = 0;   //总和
        for (int i = 1; i <= num ; i++) {
            total = total + i;
        }
        return total;   //把最终结果返回调用方
    }
}
