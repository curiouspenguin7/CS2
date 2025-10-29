//(c) A+ Computer Science
//www.apluscompsci.com
//Name -

import static java.lang.System.*;

public class WordLab2 implements Comparable<WordLab2>
{
    private String word;

    public WordLab2( String s )
    {
        word = s;
    }

    private int numVowels()
    {
        String vowels = "AEIOUaeiou";
        int vowelCount = 0;
        for (int i = 0; i < word.length(); i++)
        {
            if (vowels.indexOf(word.charAt(i)) >= 0)
                vowelCount++;
        }
        return vowelCount;
    }

    public int compareTo( WordLab2 rhs )
    {
        int vThis = this.numVowels();
        int vThat = rhs.numVowels();
        if (vThis != vThat) return vThis - vThat;        
        return this.word.compareTo(rhs.word);            
    }

    public String toString()
    {
        return word;
    }
}