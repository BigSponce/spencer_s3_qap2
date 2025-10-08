package Task2;

import java.util.Arrays;

public class MyRectangle {
    private MyPoint topLeft;
    private MyPoint bottomRight;
    
    public MyRectangle(MyPoint topLeft, MyPoint bottomRight) {
        this.topLeft = topLeft;
        this.bottomRight = bottomRight;
    }

    public MyRectangle(int x1, int y1, int x2, int y2) {
        this.topLeft = new MyPoint(x1, y1);
        this.bottomRight = new MyPoint(x2, y2);
    }
 
    public MyPoint getTopLeft() {
        return this.topLeft;
    }
 
    public void setTopLeft(MyPoint topLeft) {
        this.topLeft = topLeft;
    }
 
    public MyPoint getBottomRight() {
        return this.bottomRight;
    }
 
    public void setBottomRight(MyPoint bottomRight) {
        this.bottomRight = bottomRight;
    }
 
    public int getTopLeftX() {
        return topLeft.getX();
    }
 
    public void setTopLeftX(int x) {
        topLeft.setX(x);
    }
 
    public int getTopLeftY() {
        return topLeft.getY();
    }
 
    public void setTopLeftY(int y) {
        topLeft.setY(y);
    }
 
    public int getBottomRightX() {
        return bottomRight.getX();
    }
 
    public void setBottomRightX(int x) {
        bottomRight.setX(x);
    }
 
    public int getBottomRightY() {
        return bottomRight.getY();
    }
 
    public void setBottomRightY(int y) {
        bottomRight.setY(y);
    }
 
    public int[] getTopLeftXY() {
        return topLeft.getXY();
    }
 
    public void setTopLeftXY(int x, int y) {
        topLeft.setXY(x, y);
    }
 
    public int[] getBottomRightXY() {
        return bottomRight.getXY();
    }
 
    public void setBottomRightXY(int x, int y) {
        bottomRight.setXY(x, y);
    }
 
    public String toString() {
        return "MyRectangle[topLeft=" + Arrays.toString(this.getTopLeftXY()) + ",bottomRight=" + Arrays.toString(this.getBottomRightXY()) + "]";
    }

    public int getWidth() {
        return Math.abs(bottomRight.getX() - topLeft.getX());
    }
 
    public int getHeight() {
        return Math.abs(bottomRight.getY() - topLeft.getY());
    }
 
    public int getArea() {
        return getWidth() * getHeight();
    }
 
    public int getPerimeter() {
        return 2 * (getWidth() + getHeight());
    }
}
