package StringDsaQuestions;

public class CountOfVowels {

    public long countOfVowelsUsingStream(String str)
    {
        if(str == null || str.isEmpty())
            return 0;
        String vowels = "AEIOUaeiou";

        return str.chars().filter(ch -> vowels.indexOf(ch) != -1).count();
    }

    public int vowelsCount(String str)
    {
        int count = 0;
        str = str.toLowerCase();
        for(int i=0; i<str.length(); i++)
        {
            if(str.charAt(i) == 'a' || str.charAt(i) == 'e' || str.charAt(i) == 'i' || str.charAt(i) == 'o' || str.charAt(i) == 'u')
                count++;
        }
        return count;
    }

    public static void main(String[] args) {
        CountOfVowels cv = new CountOfVowels();
        String str = "Elephant";
        int count = cv.vowelsCount(str);
        System.out.println(str+" : "+count);
        System.out.println(cv.countOfVowelsUsingStream(str));
    }
}
