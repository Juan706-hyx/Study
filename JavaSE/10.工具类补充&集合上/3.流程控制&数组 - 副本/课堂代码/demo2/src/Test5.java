public class Test5 {
    public static void main(String[] args) {
        //double result = add(10.1, 20.2);
        //String result = add("张三", 20);
        String result = add("张三",20);

        System.out.println("方法返回值为："+result);
    }
    public static int add(int num){
        int sum = 0;
        for (int i = 1; i <= num ; i++) {
            sum = sum + i;
        }
        return sum;
    }
    public static int add(int num1,int num2){
        int sum = num1 + num2;
        return sum;
    }
    public static double add(double num1,double num2){
        double sum = num1 + num2;
        return sum;
    }
    public static String add(String name,int age){
        return "姓名为："+name+"的学生，年龄为："+age;
    }
    public static void add(int age,String name){
        System.out.println("年龄为："+age+"的学生，姓名为："+name);
    }
}
