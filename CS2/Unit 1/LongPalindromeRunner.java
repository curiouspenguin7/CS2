//© A+ Computer Science  -  www.apluscompsci.com
//Name -
//Date - 
//Class -
//Lab  -

import java.util.ArrayList;
import static java.lang.System.*;

public class LongPalindromeRunner
{
    public static void main(String args[])
    {
        // sample data from the lab
        String[] words = {
            "bobcat",
            "bobracecarcat",
            "alligatorslikegroovycatslikemadamandrooroo",
            "idrovetothelibraryinmyracecartolearnaboutpanama"
        };

        for (String word : words)
        {
            out.println("Word: " + word);
            
            // print all palindromes
            ArrayList<Palin> palins = LongPalindrome.getAllPalins(word);
            out.println(palins);

            // print longest palindrome
            Palin longest = LongPalindrome.getLongestPalin(word);
            out.println(longest);

            out.println();
        }
    }
}
