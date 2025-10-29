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
import static java.lang.System.*;

public class StudentsAndGradesRunner
{
	public static void main( String args[] ) throws IOException
	{
		try{
			Scanner file = new Scanner(new File("students.dat"));
			StudentsAndGrades sag = new StudentsAndGrades();

			int count = Integer.parseInt(file.nextLine().trim());
			for(int i=0; i<count; i++){
				String line = file.nextLine().trim();
				if(line.length()==0){ i--; continue; } 
				sag.setStudent(line);
			}
			out.print(sag);  
			file.close();
		}catch(Exception e){
			out.println("students.dat not found or invalid format.");
		}

		try{
			Scanner file2 = new Scanner(new File("students2.dat"));
			StudentsAndGrades sag2 = new StudentsAndGrades();

			int count2 = Integer.parseInt(file2.nextLine().trim());
			for(int i=0; i<count2; i++){
				String line = file2.nextLine().trim();
				if(line.length()==0){ i--; continue; }
				sag2.setStudent(line);
			}
			out.print(sag2);
			file2.close();
		}catch(Exception e){
		}
	}
}
