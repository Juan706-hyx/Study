public class Calculator {
    public String brand;
    public int size;

    public double add(double num1, double num2){
        return num1 + num2;
    }
    public double sub(double num1, double num2){
        return num1 - num2;
    }
    public void show(){
        System.out.println("计算器的品牌为："+brand+",尺寸为："+size);
    }
}
