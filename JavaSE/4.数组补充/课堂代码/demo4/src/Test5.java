public class Test5 {
    public static void main(String[] args) {
        int[] ages = {5, 12, 90, 18, 77, 76, 45, 28, 59, 72};

        for (int i = 0; i < ages.length; i++) {
            System.out.print(ages[i]+" ");
        }
        System.out.println();
        for(int age : ages){
            System.out.print(age+" ");
        }
    }
}
