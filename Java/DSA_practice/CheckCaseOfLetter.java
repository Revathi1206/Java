package Java.DSA_practice;

import java.util.*;

public class CheckCaseOfLetter {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        char c = sc.next().trim().charAt(0);
        String a = sc.nextLine().trim();

        if ((int) c > 64 && (int) c < 91)
            System.out.println("Upper Case Letter");
        else
            System.out.println("Lower Case Letter");

        System.out.println(a);
    }
}
