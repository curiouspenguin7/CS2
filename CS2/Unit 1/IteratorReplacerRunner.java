//(c) A+ Computer Science
//www.apluscompsci.com

import java.util.ArrayList;
import java.util.Arrays;
import java.util.ListIterator;
import static java.lang.System.*;

public class IteratorReplacerRunner
{
	public static void main ( String[] args )
	{
		//add test cases	
		IteratorReplacer replacer1 = new IteratorReplacer("a b c a b c a a", "a", "z");
		replacer1.replace();
		System.out.println(replacer1);	
	}
}