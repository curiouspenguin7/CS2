//(c) A+ Computer Science
//www.apluscompsci.com
//Name - Mayon Mageswaran

import java.util.*;
import java.io.*;

public class HistogramTwo
{
	private Map<String,Integer> histogram;

	public HistogramTwo(String line)
	{
		histogram = new TreeMap<String,Integer>();

		String[] parts = line.split(" ");
		for(String s : parts)
		{
			if(!histogram.containsKey(s))
				histogram.put(s, 1);
			else
				histogram.put(s, histogram.get(s) + 1);
		}
	}

	public int getValue(String s)
	{
		return histogram.getOrDefault(s, 0);
	}

	public String toString()
	{
		String output = "char 1---5----01---5\n";
		for(String key : histogram.keySet())
		{
			output += key + " ";
			for(int i = 0; i < histogram.get(key); i++)
			{
				output += "*";
			}
			output += "\n";
		}
		return output + "\n";
	}
}
