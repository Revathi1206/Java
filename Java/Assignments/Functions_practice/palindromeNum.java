package Java.Assignments.Functions_practice;

import java.util.*;

public class palindromeNum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        System.out.println(isPalindrome(num));
    }

    static boolean isPalindrome(int num) {
        int dup = num;
        int sum = 0;
        while (dup != 0) {
            int r = dup % 10;
            sum = sum * 10 + r;
            dup /= 10;
        }
        if (num == sum)
            return true;
        return false;
    }
}
