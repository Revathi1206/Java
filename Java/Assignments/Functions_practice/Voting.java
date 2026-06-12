package Java.Assignments.Functions_practice;

import java.util.*;

public class Voting {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int age = sc.nextInt();
        if (isElegible(age))
            System.out.println("you can vote");
        else
            System.out.println("you are not eligible");
    }

    static boolean isElegible(int age) {
        if (age >= 18)
            return true;
        return false;
    }
}
