package Java.DSA.Arrays;

import java.util.*;

public class LinearSearchInString {
    public static void main(String[] args) {
        String str = "Revathi";
        char target = 's';

        System.out.println(isThere(str, target));

        for (char i : str.toCharArray()) {
            System.out.print(i + " ");
        }

    }

    static boolean isThere(String str, char target) {
        if (str.length() == 0)
            return false;

        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == target)
                return true;
        }

        return false;
    }
}
