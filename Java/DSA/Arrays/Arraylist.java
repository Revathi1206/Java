package Java.DSA.Arrays;

import java.util.*;

public class Arraylist {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> list = new ArrayList<>(10);
        list.add(23);
        list.add(23);
        list.add(23);
        list.add(334);
        list.add(31);
        // System.out.println(list);
        // System.out.println(list.contains(34));
        // System.out.println(list.set(0, 99));
        // System.out.println(list.get(3));
        // System.out.println(list);

        // multidimensional array

        ArrayList<ArrayList<Integer>> list2 = new ArrayList<>();

        for (int i = 0; i < 3; i++) {
            list2.add(new ArrayList<>());
        }

        // intialisation
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++)
                list2.get(i).add(sc.nextInt());
        }

        // printing elements

        for (int i = 0; i < 3; i++) {

            System.out.print(list2.get(i));

        }
    }
}
