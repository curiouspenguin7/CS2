//(c) A+ Computer Science
//www.apluscompsci.com

//Name -

import java.util.Map;
import java.util.TreeMap;
import java.util.Scanner;
import static java.lang.System.*;

public class SpanishToEnglish
{
	private Map<String,String> pairs;

	public SpanishToEnglish()
	{
		pairs = new TreeMap<String,String>();
	}

	public void putEntry(String entry)
	{
		String[] list = entry.split(" ", 2);
		if(list.length == 2) {
			String key = list[0].trim();
			String val = list[1].trim();
			if(!key.isEmpty() && !val.isEmpty()) {
				pairs.put(key, val);
			}
		}
	}

	public String translate(String sent)
	{
		Scanner chop = new Scanner(sent);
		StringBuilder sb = new StringBuilder();
		boolean first = true;

		while(chop.hasNext()){
			String token = chop.next();

			int start = 0;
			int end = token.length() - 1;
			while(start <= end && !Character.isLetterOrDigit(token.charAt(start))) start++;
			while(end >= start && !Character.isLetterOrDigit(token.charAt(end))) end--;

			String lead = (start > 0) ? token.substring(0, start) : "";
			String core = (start <= end) ? token.substring(start, end + 1) : "";
			String trail = (end < token.length() - 1) ? token.substring(end + 1) : "";

			String translated = pairs.get(core);
			if(translated != null) core = translated;

			if(!first) sb.append(" ");
			sb.append(lead).append(core).append(trail);
			first = false;
		}

		chop.close();
		return sb.toString();
	}

	public String toString()
	{
		return pairs.toString().replaceAll("\\,", "\n");
	}
}
