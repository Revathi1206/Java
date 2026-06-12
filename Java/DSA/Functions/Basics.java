package Java.DSA.Functions;

import java.util.*;

public class Basics {
    public static void main(String args[]) {
        System.out.print(retString());
        greet("revathi");

        manyParams(1, 2, 3, 4, 5, 67);
    }

    static String retString() {
        Scanner sc = new Scanner(System.in);
        String str = sc.next();
        return str;
    }

    static void greet(String name) {
        System.out.print("hello " + name);
    }

    static void manyParams(int... arr) {
        System.out.println(Arrays.toString(arr));
    }

}
