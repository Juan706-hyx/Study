public class Test6 {
    public static void main(String[] args) {
        int i = 5;
        //int j = i++;
        //int j = ++i;
        //System.out.println("i="+i+",j="+j);

        //i = i++;
        //System.out.println("i="+i);

        int num1 = 10;
        int num2 = 20;
        int temp = 0;

        temp = num1;
        num1 = num2;
        num2 = temp;

        System.out.println("num1="+num1+",num2="+num2);

    }
}
