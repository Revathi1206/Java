package Java.Assignments.Functions_practice;

import java.util.*;

public class Circumference {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int radius = sc.nextInt();

        System.out.println(perimeter(radius));
    }

    static int perimeter(int radius) {
        int peri = (int) (2 * 3.14 * radius);
        return peri;
    }
}
