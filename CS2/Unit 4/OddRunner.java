//(c) A+ Computer Science
//www.apluscompsci.com
//Name -

import java.io.*;
import java.util.*;

public class OddRunner
{
    public static void main(String args[]) throws IOException
    {
        Scanner file = new Scanner(new File("oddeven.dat"));
        while (file.hasNextLine()) {
            String line = file.nextLine().trim();
            if (!line.isEmpty())
                System.out.println(new OddEvenSets(line));
        }
        file.close();
    }
}
