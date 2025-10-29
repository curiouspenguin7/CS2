//(c) A+ Computer Science
//www.apluscompsci.com
//Name -

import java.util.Scanner;
import static java.lang.System.*;

public class MonsterTwoRunner
{
	public static void main( String args[] )
	{
		Scanner keyboard = new Scanner(System.in);
		
		//ask for name and size
		out.print("Enter 1st monster's name : ");
		String name1 = keyboard.next();
		out.print("Enter 1st monster's size : ");
		int size1 = keyboard.nextInt();
		
		//instantiate monster one
		Monster m1 = new SkeletonTwo(name1, size1);
		
		//ask for name and size
		out.print("Enter 2nd monster's name : ");
		String name2 = keyboard.next();
		out.print("Enter 2nd monster's size : ");
		int size2 = keyboard.nextInt();
		
		//instantiate monster two
		Monster m2 = new SkeletonTwo(name2, size2);

		out.println("Monster 1 - " + m1);
		out.println("Monster 2 - " + m2);

		if(m1.isBigger(m2))
			out.println("Monster one is bigger than Monster two.");
		else if(m1.isSmaller(m2))
			out.println("Monster one is smaller than Monster two.");
		else
			out.println("Monster one is the same size as Monster two.");

		if(m1.namesTheSame(m2))
			out.println("Monster one has the same name as Monster two.");
		else
			out.println("Monster one does not have the same name as Monster two.");

		keyboard.close();
	}
}