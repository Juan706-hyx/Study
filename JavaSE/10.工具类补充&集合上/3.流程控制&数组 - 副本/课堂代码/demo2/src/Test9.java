public class Test9 {
    public static void main(String[] args) {
        int[] ages = {105, 12, 90, 18, 77, 76, 45, 98, 59, 172};
        //int maxValue = getMaxValue(ages);
        //System.out.println("最大值为："+maxValue);

        int index = getIndex(ages, 182);
        System.out.println("找到元素的下标是："+index);
    }
    /**
     * 获取数组中的最大值
     * @param array 要查找的数组
     * @return 找到的最大值
     */
    public static int getMaxValue(int[] array){
        int max = array[0];      //假定第一个元素就是最大值
        for (int i = 1; i < array.length; i++) {
            if(array[i] > max){
                max = array[i];   //用更大的数来更新max中记录的最大值
            }
        }
        return max;
    }

    /**
     * 在数组中查找某个值的位置/下标
     * @param array 要查找的数组
     * @param value 要查找的值
     * @return 该值的下标
     */
    public static int getIndex(int[] array,int value){
        int index = -1;    //代表元素的下标
        for (int i = 0; i < array.length; i++) {
            if(array[i] == value){
                index = i;  //记录找到的元素的下标
                break;      //后面不要比较了
            }
        }
        return index;
    }
}
