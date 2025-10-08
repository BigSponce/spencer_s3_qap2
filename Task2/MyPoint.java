package Task2;

public class MyPoint {
    private int x;
    private int y;

    public MyPoint(int x, int y) { // Constructor to use MyPoint in the MyLine file
        this.x = x;
        this.y = y;
    }

    // getters and setters for Y and X
    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public int[] getXY() {
        return new int[] { x, y };
    }

    public void setXY(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public String toString() { // Added to see real numbers and not just something like Task2.MyPoint@4e0e2f2a.
        return "(" + x + ", " + y + ")";
    }
}
