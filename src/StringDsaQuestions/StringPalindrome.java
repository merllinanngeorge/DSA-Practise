package StringDsaQuestions;

public class StringPalindrome {

    public static boolean checkPalindrome(String str) {
        int left = 0;
        int right = str.length() - 1;
        while (left < right) {
            if (str.charAt(left) != str.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println("and : "+ StringPalindrome.checkPalindrome("and"));
        System.out.println("malayalam : "+ StringPalindrome.checkPalindrome("malayalam"));
        System.out.println("a : "+ StringPalindrome.checkPalindrome("a"));
        System.out.println("abc : "+ StringPalindrome.checkPalindrome("abc"));

    }
}
