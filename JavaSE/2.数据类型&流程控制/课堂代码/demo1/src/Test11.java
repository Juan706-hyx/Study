public class Test11 {
    public static void main(String[] args) {
        int num = 1;     //加数
        int total = 0;   //总和
        /*while (num <= 100){
            total = total + num;   //累加
            num++;                 //加数自增1
        }*/
        /*do{
            total = total + num;   //累加
            num++;                 //加数自增1
        }while (num <= 100);*/
        for(int i = 1;
            i <= 100;
            i++){
            total = total + i;   //累加
        }
        System.out.println("累加的和为："+total);
    }
}
