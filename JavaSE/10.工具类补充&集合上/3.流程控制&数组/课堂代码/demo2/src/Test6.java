public class Test6 {
    public static void main(String[] args) {
        test1();
    }

    public static void test1(){
        /*//定义数组
        int[] ages = new int[6];    //分配24个字节的空间
        //给数组元素赋值
        ages[0] = 50;
        ages[1] = 25;
        ages[2] = 35;
        ages[3] = 45;
        ages[4] = 55;
        ages[5] = 65;*/

        //定义数组的同时给元素赋值(前提是知道各个元素的值)
        //int[] ages = new int[]{50,25,35,45,55,65};
        int[] ages = {50,25,35,45,55,65};

        //输出每个数组元素的值
        for (int i = 0; i < ages.length; i++) {
            System.out.print(ages[i]+" ");
        }
        System.out.println();
        System.out.println("最后一个元素是："+ages[ages.length-1]);
    }
}
