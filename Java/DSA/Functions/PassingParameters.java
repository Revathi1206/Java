package Java.DSA.Functions;

import java.util.*;

public class PassingParameters {
    public static void main(String[] args) {
        String str = "Revathi";
        changeStr(str);

        // here string doesn't changes
        System.out.println(str);

        // string actually chnages here
        char str2[] = { 'r', 'e', 'v', 'a', 't', 'h', 'i' };
        changeString(str2);
        System.out.println(str2[0]);
        System.out.println(Arrays.toString(str2));
        int nums[] = { 1, 2 };
        String arr = Arrays.toString(nums);

    }

    static void changeStr(String str) {
        str = "revathi";
    }

    static void changeString(char[] str) {
        str[0] = 'r';
    }
}
