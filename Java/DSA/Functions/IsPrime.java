package Java.DSA.Functions;

import java.util.*;

public class IsPrime {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(isPrime(n));
    }

    static boolean isPrime(int n) {
        int i = 2;
        if (n == 1)
            return false;
        for (; i * i <= n; i++) {
            if (n % i == 0)
                return false;
        }
        return true;
    }
}
