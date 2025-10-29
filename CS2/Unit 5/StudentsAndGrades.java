//(c) A+ Computer Science
//www.apluscompsci.com
//Name -

import java.io.File;
import java.io.IOException;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.Scanner;
import java.util.Arrays;

public class StudentsAndGrades
{
	private Map<Integer,Set<String>> map;

	public StudentsAndGrades()
	{
		map = new TreeMap<Integer,Set<String>>();
	}

	public void setStudent(String line)
	{
		if(line == null || line.trim().length() == 0) return;
		String[] parts = line.trim().split("\\s+");
		if(parts.length < 2) return;

		String name = parts[0];
		int grade = Integer.parseInt(parts[1]);

		if(!map.containsKey(grade)) {
			map.put(grade, new TreeSet<String>());
		}
		map.get(grade).add(name);
	}

	public String getNames( Integer grade )
	{
		Set<String> names = map.get(grade);
		if(names == null) return "";
		StringBuilder sb = new StringBuilder();
		for(String n : names){
			sb.append(n).append(" ");
		}
		return sb.toString();
	}

	public String toString()
	{
		String output="";
		for(Integer g : map.keySet()){
			output += g + " group == " + getNames(g) + "\n";
		}
		return output;
	}
}
