package StringDsaQuestions;

public class StringPalindromeExample {
    public static boolean isPalindrome(String str)
    {
        int left = 0;
        int right = str.length() - 1;
        while(left <= right)
        {
            if( str.charAt(left) != str.charAt(right))
            {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }


    public static void main(String[] args) {
        String str = "malayalam";
        String str2 = "hello";

        System.out.println(str+" : "+isPalindrome(str));
        System.out.println(str2+" : "+isPalindrome(str2));
    }
}
