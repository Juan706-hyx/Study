import java.util.Arrays;

public class Test9 {
    public static void main(String[] args) {
        test2();
    }

    /**
     * 不规则的二维数组
     */
    public static void test2(){
        int[][] school = new int[4][];
        school[0] = new int[3];
        school[1] = new int[2];
        school[2] = new int[2];
        school[3] = new int[3];

        for (int i = 0; i < school.length; i++) {
            for (int j = 0; j < school[i].length; j++) {
                school[i][j] = (i+1)*10+j;
            }
        }
        for (int i = 0; i < school.length; i++) {
            for (int j = 0; j < school[i].length; j++) {
                System.out.print(school[i][j] + " ");
            }
            System.out.println();
        }

    }

    /**
     * 规则的二维数组
     */
    public static void test1(){
        int[][] school = new int[4][3];

        for (int i = 0; i < school.length; i++) {
            for (int j = 0; j < school[i].length; j++) {
                school[i][j] = (i+1)*10+j;
            }
        }
        for (int i = 0; i < school.length; i++) {
            for (int j = 0; j < school[i].length; j++) {
                System.out.print(school[i][j] + " ");
            }
            System.out.println();
        }
    }
}
