//(c) A+ Computer Science
//www.apluscompsci.com
//Name - Mayon Mageswaran

import java.util.*;

public class Histogram
{
	private Map<String,Integer> histogram;

	public Histogram( String line )
	{
		histogram = new TreeMap<String,Integer>();

		// Split the line into tokens separated by spaces
		String[] parts = line.split(" ");

		for(String s : parts)
		{
			if(!histogram.containsKey(s))
				histogram.put(s, 1);
			else
				histogram.put(s, histogram.get(s) + 1);
		}
	}
	
	public int getValue( String s )
	{
		return histogram.getOrDefault(s, 0);
	}

	public String toString()
	{
		String output = "";
		for(String key : histogram.keySet())
		{
			output += key + " count = " + histogram.get(key) + "\n";
		}
		return output + "\n";
	}
}
