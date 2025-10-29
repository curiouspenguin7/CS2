//(c) A+ Computer Science
//www.apluscompsci.com
//Name -

import java.util.*;

public class OddEvenSets
{
    private Set<Integer> odds;
    private Set<Integer> evens;

    public OddEvenSets()
    {
        odds = new TreeSet<Integer>();
        evens = new TreeSet<Integer>();
    }

    public OddEvenSets(String line)
    {
        odds = new TreeSet<Integer>();
        evens = new TreeSet<Integer>();
        for (String s : line.split(" ")) {
            int num = Integer.parseInt(s);
            if (num % 2 == 0)
                evens.add(num);
            else
                odds.add(num);
        }
    }

    public String toString()
    {
        return "ODDS : " + odds + "\nEVENS : " + evens + "\n";
    }
}
