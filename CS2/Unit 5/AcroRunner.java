//(c) A+ Computer Science
//www.apluscompsci.com
//Name -
import java.io.File;
import java.io.IOException;
import java.util.Scanner;
import static java.lang.System.*;

public class AcroRunner
{
    public static void main( String args[] ) throws IOException
    {
        Acronyms ac = new Acronyms();

        // add test cases (from the sample)
        ac.putEntry("TSO - Texas State Optical");
        ac.putEntry("PDA - Personal Display of Affection");
        ac.putEntry("RBI - Runs Batted In");
        ac.putEntry("SO - Strike Out");
        ac.putEntry("FG - Field Goal");
        ac.putEntry("CPU - Central Processing Unit");
        ac.putEntry("HD - Hard Drive");
        ac.putEntry("PU - Pick Up");

        out.println("==== MAP CONTENTS ====");
        out.println(ac.toString());

        out.println("==== READ LINES ====");
        String[] lines = new String[] {
            "I drove my PU to TSO to get a HD. My CPU has a virus.",
            "I sometimes SO when trying to kick a FG. I had 2 RBI",
            "at the game. I saw 2 PDA infractions in the hall."
        };

        for(String line : lines){
            out.println(ac.convert(line));
        }

        out.println("# of data sets in the file - 8");
    }
}
