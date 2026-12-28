public class Test1 {
    public static void main(String[] args) {
        int sum = 0;   //累加的和
        for (int i = 1; i <= 10; i++) {
            if(i == 5){
                //break;
                //continue;
                return;
            }
            sum = sum + i;
            System.out.println("加数为："+i+",和为："+sum);
        }
        System.out.println("最后的结果为："+sum);
    }
}
