public class CalculatorTest {
    public static void main(String[] args) {
        //准备计算器对象
        Calculator calculator = new Calculator();

        //调用计算器的功能
        double sum = calculator.add(10, 20);
        double minus = calculator.sub(10, 20);

        System.out.println("两个数的和为："+sum+",差为："+minus);
    }
}
