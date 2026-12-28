public class PointTest {
    public static void main(String[] args) {
        Point p1 = new Point(10,20);
        Point p2 = new Point(30,40);

        double distance = p1.getDistance(p2);
        System.out.println("两个点之间的距离是："+distance);
    }
}
