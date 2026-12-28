public class Test2 {
    public static void main(String[] args) {
         int[] ages = {5, 12, 90, 18, 77, 76, 45, 28, 59, 72};
         deleteElement(ages,5);
        for (int i = 0; i < ages.length; i++) {
            if(ages[i] != 0){                  //0代表无效数据
                System.out.print(ages[i]+" ");
            }
        }
    }
    /**
     * 删除数组中的指定位置的元素
     * @param array 被删除元素的数组
     * @param index 要删除的元素的下标
     */
    public static void deleteElement(int[] array,int index){
        //从index位置开始，后面元素逐个往前挪一位
        for (int i = index; i < array.length-1; i++) {
             array[i] = array[i+1];
        }
        //将末尾元素置为无效
        array[array.length-1] = 0;
    }
}
