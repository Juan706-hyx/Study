public class Test6 {
    public static void main(String[] args) {
        int result = add(10, 20,30,40,50);
        System.out.println("和为："+result);
    }

    public static int add(int num1,int  num2,int ... array){
        int total =  num1 + num2;
        for (int num : array) {
            total = total + num;
        }
        return total;
    }

    /*public static int add(int num1,int num2){
        return num1 + num2;
    }
    public static int add(int num1,int num2,int num3){
        return num1 + num2 + num3;
    }*/
}
