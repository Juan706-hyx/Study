public class Point {
    public int x;
    public int y;

    //alt + insert
    public Point() {
    }
    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public double getDistance(Point other){
       return Math.sqrt((this.x - other.x)*(this.x - other.x) + (this.y - other.y)*(this.y - other.y));
    }

}

