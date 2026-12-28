public class Test1 {
    public static void main(String[] args) {
        int[] ages1 = {5, 12, 90, 18, 77, 76, 45, 28, 59, 72};
        /*int[] ages2 = reverseArray1(ages1);
        for (int i = 0; i < ages2.length; i++) {
            System.out.print(ages2[i]+" ");
        }*/
        reverseArray2(ages1);
        for (int i = 0; i < ages1.length; i++) {
            System.out.print(ages1[i]+" ");
        }
    }
    /**
     * 反转数组
     * @param array 被反转的数组
     * @return 反转后的数组
     */
    public static int[] reverseArray1(int[] array){
        int[] newArray = new int[array.length];
        for (int i = 0; i < array.length; i++) {
            newArray[i] = array[array.length-1-i];
        }
        return newArray;
    }

    /**
     * 反转数组
     * @param array 被反转的数组
     */
    public static void reverseArray2(int[] array){
        for (int i = 0; i < array.length/2; i++) {
            int temp = array[i];
            array[i] = array[array.length-1-i];
            array[array.length-1-i] = temp;
        }
    }
}
