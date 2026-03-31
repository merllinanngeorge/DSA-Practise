package StringDsaQuestions;

public class StringShiftN {

    public static String shiftByN(String str, int n)
    {
        StringBuilder res = new StringBuilder();
        for(int i=0; i<str.length(); i++)
        {
            char ch = str.charAt(i);
            if(ch >='a' && ch <= 'z')
            {
                char shifted = (char) ((ch - 'a' + n) % 26 + 'a');
               res.append(shifted);
            } else if (ch >='A' && ch <= 'Z') {
                char shifted = (char) ((ch - 'A' + n) % 26 + 'A');
                res.append(shifted);
            }
            else
            {
                res.append(str.charAt(i));
            }
        }
        return res.toString();
    }

    public static void main(String[] args) {
        String str = "Hello";
        int num = 2;
        System.out.println(str);
        String res = shiftByN(str, num);
        System.out.println(res);
    }
}
