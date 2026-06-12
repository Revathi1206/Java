package Java.DSA_practice;

public class Switch {
    public static void main(String args[]) {
        int a = 3;
        switch (a) {
            case 1:
                System.out.println(23);
                break;
            case 2:
                System.out.println(34);
                break;
            default:
                System.out.println(542);
                break;
            case 3:
                System.out.println(344);

        }

        switch (a) {
            case 1 -> System.out.println("monday");
            case 2 -> System.out.println("tuesday");
            case 3 -> System.out.println("wensday");
            case 4 -> System.out.println("thursday");
            case 5 -> System.out.println("friday");
            case 6 -> System.out.println("saturday");
            case 7 -> System.out.println("sunday");
        }

        switch (a) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                System.out.println("weekday");
                break;
            case 6:
            case 7:
                System.out.println("weekend");

        }

        switch (a) {
            case 1, 2, 3, 4, 5 -> System.out.print("weekday");

            case 6, 7 -> System.out.println("weekend");
        }

        // try nested switch also
    }
}
