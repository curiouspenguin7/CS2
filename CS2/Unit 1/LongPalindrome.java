import java.util.ArrayList;

public class LongPalindrome
{
    public static ArrayList<Palin> getAllPalins(String word)
    {
	/*
	*method getAllPalins will return an array list that contains
	*all of the palindromes contained within word
	*palindromes must have a minimum length of 2
	*/
        ArrayList<Palin> list = new ArrayList<Palin>();

        for (int i = 0; i < word.length(); i++)
        {
            for (int j = i + 2; j <= word.length(); j++) 
            {
                String sub = word.substring(i, j);

                if (isPalindrome(sub))
                {
                    Palin pal = new Palin(sub);

                    int loc = insertLocation(list, pal);
                    list.add(loc, pal);
                }
            }
        }
        return list;
    }

	/*
	*method insertLocation will look at the list and determine where to
	*put the new Palin so that the sorted order is maintained
	*/
    private static int insertLocation(ArrayList<Palin> list, Palin pal)
    {
        for (int i = 0; i < list.size(); i++)
        {
            if (pal.getWord().compareTo(list.get(i).getWord()) < 0)
            {
                return i;
            }
        }
        return list.size(); 
    }

    public static Palin getLongestPalin(String word)
    {
        ArrayList<Palin> list = getAllPalins(word);
        Palin longest = null;

        for (Palin p : list)
        {
            if (longest == null || p.getWord().length() > longest.getWord().length())
            {
                longest = p;
            }
        }
        return longest;
    }

	/*
	*method getLongestPalin will return the longest
	*palindrome contained within word
	*a palindrome must a minimum length of 2
	*/    
	private static boolean isPalindrome(String s)
    {
        int left = 0;
        int right = s.length() - 1;

        while (left < right)
        {
            if (s.charAt(left) != s.charAt(right))
            {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}
