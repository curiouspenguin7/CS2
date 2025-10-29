//(c) A+ Computer Science
//www.apluscompsci.com
//Name - Mayon Mageswaran

public class HistogramRunner
{
	public static void main( String args[] )
	{
		Histogram test1 = new Histogram("a b c d e f g h i a c d e g h i h k");
		System.out.println(test1);
		
		Histogram test2 = new Histogram("1 2 3 4 5 6 1 2 3 4 5 1 3 1 2 3 4");
		System.out.println(test2);

		Histogram test3 = new Histogram("Y U I O Q W E R T Y");
		System.out.println(test3);

		Histogram test4 = new Histogram("4 T # @ ^ # # #");
		System.out.println(test4);
	}
}
