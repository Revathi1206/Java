package Java.Assignments.Functions_practice;

import java.util.*;

public class Gradegenerator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int marks = sc.nextInt();
        System.out.println(grade(marks));
    }

    static String grade(int marks) {
        if (marks > 90)
            return "AA";
        else if (marks > 80)
            return "AB";
        else if (marks > 70)
            return "BB";
        else if (marks > 60)
            return "Bc";
        else if (marks > 50)
            return "CD";
        else if (marks > 40)
            return "DD";
        return "fail";

    }

}
