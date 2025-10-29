//(c) A+ Computer Science
//www.apluscompsci.com
//Name -
import static java.lang.System.*;

public class WordLab implements Comparable<WordLab>
{
    private String word;

    public WordLab(String s)
    {
        word = s;
    }

    // helper: count vowels in a word
    private int getVowelCount()
    {
        int count = 0;
        String vowels = "aeiouAEIOU";
        for (char c : word.toCharArray())
        {
            if (vowels.indexOf(c) != -1)
                count++;
        }
        return count;
    }

    // compare by vowel count, then alphabetically
    public int compareTo(WordLab rhs)
    {
        int diff = this.getVowelCount() - rhs.getVowelCount();
        if (diff != 0)
            return diff;
        return this.word.compareTo(rhs.word);
    }

    public String toString()
    {
        return word;
    }
}
