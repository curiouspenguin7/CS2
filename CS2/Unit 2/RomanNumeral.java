//(c) A+ Computer Science
//www.apluscompsci.com
//Name -

import static java.lang.System.*; 

public class RomanNumeral implements Comparable<RomanNumeral>
{
	private Integer number;
	private String roman;

	private final static int[] NUMBERS= {1000,900,500,400,100,90,
													50,40,10,9,5,4,1};

	private final static String[] LETTERS = {"M","CM","D","CD","C","XC",
												  "L","XL","X","IX","V","IV","I"};

	public RomanNumeral(String str)
	{
		setRoman(str);
	}

	public RomanNumeral(Integer orig)
	{
		setNumber(orig);
	}

	//write a set number method
	public void setNumber(int n)
	{
		number = n;
		roman = toRoman(n);
	}
	
	//write a set roman method
	public void setRoman(String r)
	{
		roman = (r == null) ? "" : r.toUpperCase().trim();
		number = toNumber(roman);
	}

	//write get methods for number and roman
	public int getNumber()
	{
		return number;
	}

	public String getRoman()
	{
		return roman;
	}

	public int compareTo(RomanNumeral r)
	{
		// match sample: return numeric difference (can be -4, 4, etc.)
		return this.number - r.number;
	}

	//write  toString() method
	public String toString()
	{
		return roman;
	}

	public boolean equals(Object o)
	{
		if(!(o instanceof RomanNumeral)) return false;
		return this.number.equals(((RomanNumeral)o).number);
	}

	// ----- helpers -----
	private static String toRoman(int n)
	{
		StringBuilder sb = new StringBuilder();
		for(int i = 0; i < NUMBERS.length; i++)
		{
			while(n >= NUMBERS[i])
			{
				sb.append(LETTERS[i]);
				n -= NUMBERS[i];
			}
		}
		return sb.toString();
	}

	private static int toNumber(String r)
	{
		int i = 0;
		int val = 0;
		for(int k = 0; k < NUMBERS.length; k++)
		{
			String sym = LETTERS[k];
			while(i + sym.length() <= r.length() && r.substring(i, i + sym.length()).equals(sym))
			{
				val += NUMBERS[k];
				i += sym.length();
			}
		}
		return val;
	}
}