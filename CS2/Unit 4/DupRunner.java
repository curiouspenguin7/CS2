//(c) A+ Computer Science
//www.apluscompsci.com

//Name -

import static java.lang.System.*;

public class DupRunner
{
	public static void main( String args[] )
	{
		String line1 = "a b c d e f g h a b c d e f g h i j k";
		String line2 = "one two three one two three six seven one two";
		String line3 = "1 2 3 4 5 1 2 3 4 5 1 2 3 4 5 6";

		out.println("Original List : " + line1);
		out.println("Uniques : " + UniquesDupes.getUniques(line1));
		out.println("Dupes : " + UniquesDupes.getDupes(line1));
		out.println();

		out.println("Original List : " + line2);
		out.println("Uniques : " + UniquesDupes.getUniques(line2));
		out.println("Dupes : " + UniquesDupes.getDupes(line2));
		out.println();

		out.println("Original List : " + line3);
		out.println("Uniques : " + UniquesDupes.getUniques(line3));
		out.println("Dupes : " + UniquesDupes.getDupes(line3));
		out.println();
	}
}
