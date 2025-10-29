//(c) A+ Computer Science
//www.apluscompsci.com
//Name - Mayon Mageswaran

import java.util.*;

public class RomansTwo
{
	private Map<String, Integer> m;
	
	public RomansTwo()
	{
		m = new TreeMap<String, Integer>();
		
		// Load values into the map
		m.put("I", 1);
		m.put("V", 5);
		m.put("X", 10);
		m.put("L", 50);
		m.put("C", 100);
		m.put("D", 500);
		m.put("M", 1000);
	}
	
	public int getNumber(String s)
	{
		// Split the string by spaces (multiple Roman numerals per line)
		String[] parts = s.split(" ");
		int sum = 0;
		
		for(String roman : parts)
		{
			// Add up each Roman numeral’s value
			if(m.containsKey(roman))
				sum += m.get(roman);
		}
		
		return sum;
	}
}
