package Java.DSA_practice;

import java.util.*;

public class DigFreqInNum {
    public static void main(String args[]) {
        Scanner input = new Scanner(System.in);

        String n = input.next().trim();
        int d = input.nextInt();
        int count = 0;

        for (int i = 0; i < n.length(); i++) {
            if ((int) n.charAt(i) - 48 == d) {
                count++;
            }

        }

        System.out.println(count);

    }
}
