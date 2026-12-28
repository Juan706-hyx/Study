public class Test3 {
    public static void main(String[] args) {
        int[] ages1 = {5, 12, 90, 18, 77, 76, 45, 28, 59, 72};
        int[] ages2 = insertElement(ages1,4,99);
        for (int i = 0; i < ages2.length; i++) {
           System.out.print(ages2[i]+" ");
        }
    }
    /**
     * 插入元素
     * @param array 被插入值的数组
     * @param index 要插入的位置
     * @param value 要插入的值
     * @return 插入元素后的新数组
     */
    public static int[] insertElement(int[] array,int index,int value){
        //准备新数组，长度比旧数多一位
        int[] newArray = new int[array.length+1];
        //将旧数组的元素值拷贝到新数组中
        for (int i = 0; i < array.length; i++) {
            newArray[i] = array[i];
        }
        //从后往前将元素后挪一位，直到index+1的位置截止,腾出空间
        for (int i = newArray.length-1; i > index; i--) {
            newArray[i] = newArray[i-1];
        }
        //再在index位置插入value
        newArray[index] = value;

        return newArray;
    }
}
