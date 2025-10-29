//(c) A+ Computer Science
//www.apluscompsci.com
//Name - Mayon Mageswaran

import java.io.*;
import java.util.*;

public class HistogramTwoRunner
{
	public static void main(String[] args) throws Exception
	{
		Scanner file = new Scanner(new File("histogram.dat"));

		while(file.hasNextLine())
		{
			String line = file.nextLine().trim();
			if(line.length() > 0)
			{
				HistogramTwo test = new HistogramTwo(line);
				System.out.println(test);
			}
		}

		file.close();
	}
}
