package Java.Assignments.Functions_practice;

import java.util.*;

public class Pythagoreantriplet {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        System.out.println(isPyTriplet(a, b, c));
    }

    static int max(int a, int b, int c) {
        if (a > b && a > c)
            return a;
        if (b > c)
            return b;
        return c;

    }

    static boolean isPyTriplet(int a, int b, int c) {
        int max = max(a, b, c);
        if (a == max) {
            if (Math.pow(a, 2) == Math.pow(b, 2) + Math.pow(c, 2))
                return true;
        } else if (b == max) {
            if (Math.pow(b, 2) == Math.pow(a, 2) + Math.pow(c, 2))
                return true;
        } else {
            if (Math.pow(c, 2) == Math.pow(a, 2) + Math.pow(b, 2))
                return true;

        }
        return false;
    }
}
