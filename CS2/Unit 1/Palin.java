//� A+ Computer Science  -  www.apluscompsci.com
//Name -
//Date - 
//Class -
//Lab  -

import static java.lang.System.*;
import java.util.ArrayList;

//define class Palin
public class Palin
{
	//instance variable - String
	private String word;

	//constructors
	public Palin()
	{
		word = "";
	}

	public Palin(String s)
	{
		word = s;
	}

	public void setWord(String s)
	{
		word = s;
	}

	//getLength method - returns an int
	public int getLength()
	{
		return word.length();
	}

	//getWord method - returns a String
	public String getWord()
	{
		return word;
	}

	//isPalin method - returns a boolean
	public boolean isPalin()
	{
		StringBuffer x = new StringBuffer(word);
		String y = x.reverse().toString();
		return word.equals(y);
	}

	//toString method - returns a String
	public String toString()
	{
		if(isPalin())
			return word + " is a palindrome.\n";
		else
			return word + " is not a palindrome.\n";
	}
}