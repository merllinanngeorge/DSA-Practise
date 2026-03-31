package StringDsaQuestions;

public class StringReverse {


    public String stringReverse(String str) {

        StringBuilder res  = new StringBuilder();
        for(int i = str.length() - 1; i >= 0; i--){
            res.append(str.charAt(i));
        }
        return res.toString();
    }

    public static void main(String[] args) {
        StringReverse sr = new StringReverse();
        System.out.println(sr.stringReverse("abc"));
        System.out.println(sr.stringReverse("ameya"));

        StringBuilder str = new StringBuilder("Hello");
        System.out.println(str.reverse());
    }
}
