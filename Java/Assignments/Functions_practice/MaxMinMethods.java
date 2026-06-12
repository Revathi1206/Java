package Java.DSA_practice.methods;

import java.util.*;

public class MaxMinMethods {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        System.out.println(max(a, b, c));
        System.out.println(min(a, b, c));
    }

    static int max(int a, int b, int c) {
        if (a > b && a > c)
            return a;
        if (b > c)
            return b;
        return c;

    }

    static int min(int a, int b, int c) {
        if (a < c && a < b)
            return a;
        else if (b < c)
            return b;
        return c;
    }

}
