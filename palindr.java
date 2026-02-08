public class palindr {

    void plaindrom(String s) {
        int left = 0;
        int right = s.length() - 1;

        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                System.out.println("Not Palindrome");
                return; // stop immediately
            }
            left++;
            right--;
        }

        System.out.println("Palindrome");
    }

    public static void main(String args[]) {
        palindr p = new palindr();
        p.plaindrom("madam");
    }
}
