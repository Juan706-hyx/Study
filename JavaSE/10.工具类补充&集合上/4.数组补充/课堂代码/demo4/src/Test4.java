import java.util.Arrays;

public class Test4 {
    public static void main(String[] args) {
        int[] ages1 = {5, 12, 90, 18, 77, 76, 45, 28, 59, 72};
        int[] ages2 = {5, 12, 90, 18, 77, 76, 45, 28, 59, 72};

        for (int i = 0; i < ages1.length; i++) {
            System.out.print(ages1[i]+" ");
        }
        System.out.println("\n"+Arrays.toString(ages1));
        System.out.println(Arrays.equals(ages1,ages2));

        //对数组元素排序
        Arrays.sort(ages1);
        System.out.println(Arrays.toString(ages1));
        System.out.println(Arrays.binarySearch(ages1,59));   //折半查找

        Arrays.fill(ages2,80);  //用指定数填充数组
        System.out.println(Arrays.toString(ages2));

        int[] copyArray = Arrays.copyOf(ages1, ages1.length);
        System.out.println(Arrays.toString(copyArray));
    }
}
