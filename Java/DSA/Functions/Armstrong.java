package Java.DSA.Functions;

import java.util.*;

public class Armstrong {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(isArmstrong(n));
    }

    static boolean isArmstrong(int n) {
        int dup = n;
        int sum = 0;
        while (dup != 0) {
            int r = dup % 10;
            sum += (r * r * r);
            dup /= 10;
        }
        if (sum == n)
            return true;
        return false;
    }
}
