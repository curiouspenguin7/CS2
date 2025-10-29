//(c) A+ Computer Science
//www.apluscompsci.com
//Name - 

import static java.lang.System.*;

public class StringSearch
{
	/*
	 *method countWords will count the occurrences of word in sent
	 *there may many occurrences of word or none at all
	 */
	public static int countWords(String sent, String word)
	{
		//add code here
		if(sent == null || word == null || word.length() == 0) return 0;

		String s = sent.toLowerCase();
		String w = word.toLowerCase();

		int count = 0;
		int index = 0;

		while( (index = s.indexOf(w, index)) != -1 ) {
			count++;
			index += w.length();
		}
		return count;
	}

	/*
	 *method countLetters will count the occurrences of letter in sent
	 *there may many occurrences of letter or none at all
	 */
	public static int countLetters(String sent, String letter)
	{
		//add code here
		if(sent == null || letter == null || letter.length() == 0) return 0;

		String s = sent.toLowerCase();
		String l = letter.toLowerCase();

		int count = 0;
		int L = l.length();

		for(int i = 0; i + L <= s.length(); i++) {
			if(s.substring(i, i + L).equals(l)) {
				count++;
			}
		}
		return count;
	}
}