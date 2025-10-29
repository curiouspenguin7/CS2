//(c) A+ Computer Science
//www.apluscompsci.com

//Name -

import java.util.Set;
import java.util.TreeSet;
import java.util.Arrays;
import java.util.ArrayList;
import static java.lang.System.*;

public class UniquesDupes
{
	public static Set<String> getUniques(String input)
	{
		Set<String> uniques = new TreeSet<String>();
		String[] words = input.split(" ");
		
		for(String s : words){uniques.add(s);}

		return uniques;
	}

	public static Set<String> getDupes(String input)
	{
		Set<String> uniques = new TreeSet<String>();
		Set<String> dupes = new TreeSet<String>();
		String[] words = input.split(" ");
		for(String s : words)
		{
			if(uniques.contains(s))
				dupes.add(s);
			else
				uniques.add(s);
		}
		return dupes;
	}
}