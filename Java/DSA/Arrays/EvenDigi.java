package Java.DSA.Arrays;

public class EvenDigi {
    public static void main(String[] args) {
        int nums[] = { 23, 56, 2343, 566, 23454 };
        int evenCount = 0;
        for (int i : nums) {
            if (((int) (Math.log10(i)) + 1) % 2 == 0) {
                evenCount += 1;
            }
        }

    }
}
