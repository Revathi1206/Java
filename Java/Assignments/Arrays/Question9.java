package Java.Assignments.Arrays;

import java.util.*;

public class Question9 {
    public static void main(String[] args) {
        int nums[] = { 1, 2, 3, 4, 0 };
        int index[] = { 0, 1, 2, 3, 0 };
        ArrayList<Integer> list = new ArrayList<>(10);

        for (int i = 0; i < index.length; i++) {
            list.add(index[i], nums[i]);
        }
        for (int i = 0; i < index.length; i++) {
            System.out.print(list.get(i) + " ");
        }
    }
}
