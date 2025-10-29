//(c) A+ Computer Science
//www.apluscompsci.com
//Name -
import java.io.File;
import java.io.IOException;
import java.util.Map;
import java.util.TreeMap;
import java.util.Scanner;
import static java.lang.System.*;

public class Acronyms
{
    private Map<String,String> acronymTable;

    public Acronyms()
    {
        acronymTable = new TreeMap<String,String>();
    }

    public void putEntry(String entry)
    {
        // expected format: KEY - VALUE
        int dash = entry.indexOf(" - ");
        if(dash > 0) {
            String key = entry.substring(0, dash).trim();
            String val = entry.substring(dash + 3).trim();
            if(!key.isEmpty() && !val.isEmpty()) {
                acronymTable.put(key, val);
            }
        }
    }

    public String convert(String sent)
    {
        Scanner chop = new Scanner(sent);
        String output ="";
        boolean first = true;

        while(chop.hasNext()){
            String token = chop.next();

            // preserve leading/trailing non-alphanumeric (e.g., punctuation)
            int start = 0, end = token.length() - 1;
            while(start <= end && !Character.isLetterOrDigit(token.charAt(start))) start++;
            while(end >= start && !Character.isLetterOrDigit(token.charAt(end))) end--;

            String lead = (start > 0) ? token.substring(0, start) : "";
            String core = (start <= end) ? token.substring(start, end + 1) : "";
            String trail = (end < token.length() - 1) ? token.substring(end + 1) : "";

            if(acronymTable.containsKey(core)) {
                core = acronymTable.get(core);
            }

            String piece = lead + core + trail;

            if(!first) output += " ";
            output += piece;
            first = false;
        }

        return output;
    }

    public String toString()
    {
        StringBuilder sb = new StringBuilder();
        sb.append("{");
        for(Map.Entry<String,String> e : acronymTable.entrySet()){
            sb.append(e.getKey()).append("=").append(e.getValue()).append("\n");
        }
        // remove last newline if present and close brace
        if(sb.length() > 1 && sb.charAt(sb.length()-1) == '\n'){
            sb.setLength(sb.length()-1);
        }
        sb.append("}");
        return sb.toString();
    }
}
