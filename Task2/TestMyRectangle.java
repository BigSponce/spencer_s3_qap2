package Task2;

public class TestMyRectangle {
    public static void main(String[] args) {
        MyPoint p1 = new MyPoint(2,4);
        MyPoint p2 = new MyPoint(5, 2);
        MyRectangle r1 = new MyRectangle(p1, p2);
        MyRectangle r2 = new MyRectangle(1, 2, 4, 5);

        System.out.println();
        System.out.println(r1.getTopLeft());
        System.out.println(r2.getBottomRight());
        System.out.println(r2.getTopLeftX());
        System.out.println(r2.getTopLeftY());
        System.out.println(r1.getBottomRightX());
        System.out.println(r1.getBottomRightY());

        r1.setTopLeft(p2);
        r1.setBottomRight(p1);
        System.out.println();
        System.out.println(r1.getTopLeft());
        System.out.println(r2.getBottomRight());

        r2.setTopLeftX(4);
        r2.setTopLeftY(2);
        r2.setBottomRightX(9);
        r2.setBottomRightY(1);

        System.out.println();
        System.out.println(r1.toString());
        System.out.println(r2.toString());

        System.out.println(r1.getWidth());
        System.out.println(r2.getHeight());
        System.out.println(r1.getArea());
        System.out.println(r2.getPerimeter());
    }
}
