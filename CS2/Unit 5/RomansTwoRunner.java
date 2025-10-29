//(c) A+ Computer Science
//www.apluscompsci.com
//Name - Mayon Mageswaran

public class RomansTwoRunner
{
	public static void main(String[] args)
	{
		RomansTwo test = new RomansTwo();
		
		System.out.println(test.getNumber("V I I"));   // 6
		System.out.println(test.getNumber("X X"));     // 20
		System.out.println(test.getNumber("C D M"));   // 1600
		System.out.println(test.getNumber("L"));       // 50
	}
}
