package DSA.Strings_practice;

public class palindrome {
    public static void main(String[] args) {
        String str = "abacba";

        System.out.println(isPlaindrome(str));

    }

    static boolean isPlaindrome(String str) {
        int i = 0;
        int j = str.length() - 1;
        while (i <= j) {
            if (str.charAt(i) != str.charAt(j))
                return false;
            i++;
            j--;
        }
        return true;
    }
}
