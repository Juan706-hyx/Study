public class Test8 {
    public static void main(String[] args) {
        int[] ages = new int[]{10,30};
        System.out.println("方法调用前：ages[0]="+ages[0]+",ages[1]="+ages[1]);
        swap(ages);
        System.out.println("方法调用后：ages[0]="+ages[0]+",ages[1]="+ages[1]);
    }

    public static void swap(int[] nums){
        int temp = nums[0];
        nums[0] = nums[1];
        nums[1] = temp;
    }
}
