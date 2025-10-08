package Task2;

import java.util.Arrays;

public class TestMyLine {
    public static void main(String[] args) {
        MyLine l1 = new MyLine(1, 1, 2,2);
        MyPoint p1 = new MyPoint(1,3);
        MyPoint p2 = new MyPoint(3, 1);
        MyLine l2 = new MyLine(p1, p2);

        System.out.println();
        System.out.println(l1.getBegin());
        System.out.println(l2.getEnd());

        System.out.println();
        l1.setBegin(p1);
        l2.setEnd(p2);
        System.out.println(l1.getBeginX());
        System.out.println(l1.getBeginY());
        System.out.println(l2.getEndX());
        System.out.println(l2.getEndY());
        System.out.println(Arrays.toString(l1.getEndXY()));
        System.out.println(Arrays.toString(l2.getBeginXY()));

        System.out.println(l1.getLength());
        System.out.println(l2.getGradient());
        System.out.println(l1.toString());
        System.out.println(l2.toString());
    }
}
