public class Test7 {
    public static void main(String[] args) {
        //int[] ages = new int[]{10,20,30,40};
        int i = 10;
        int j = 30;
        System.out.println("方法调用前：i="+i+",j="+j);
        swap(i,j);
        System.out.println("方法调用后：i="+i+",j="+j);
    }

    public static void swap(int num1,int num2){
        int temp = num1;
        num1 = num2;
        num2 = temp;
    }
}
