//(c) A+ Computer Science
//www.apluscompsci.com
//Name -

import java.util.*;
import java.io.*; 

public class WordSearch
{
    private String[][] m;

    public WordSearch( int size, String str )
    {
        m = new String[size][size];
        int k = 0;
        for(int r = 0; r < size; r++)
        {
            for(int c = 0; c < size; c++)
            {
                m[r][c] = str.substring(k, k+1);
                k++;
            }
        }
    }

    public boolean isFound( String word )
    {
        int rows = m.length;
        int cols = m[0].length;
        for(int r = 0; r < rows; r++)
        {
            for(int c = 0; c < cols; c++)
            {
                if(m[r][c].equals(word.substring(0,1)))
                {
                    if(checkRight(word, r, c)) return true;
                    if(checkLeft(word, r, c)) return true;
                    if(checkUp(word, r, c)) return true;
                    if(checkDown(word, r, c)) return true;
                    if(checkDiagUpRight(word, r, c)) return true;
                    if(checkDiagUpLeft(word, r, c)) return true;
                    if(checkDiagDownLeft(word, r, c)) return true;
                    if(checkDiagDownRight(word, r, c)) return true;
                }
            }
        }
        return false;
    }

	public boolean checkRight(String w, int r, int c)
    {
        int len = w.length();
        if(c + len > m[0].length) return false;
        for(int i = 0; i < len; i++)
        {
            if(!m[r][c+i].equals(w.substring(i,i+1))) return false;
        }
		return true;
	}

	public boolean checkLeft(String w, int r, int c)
	{
        int len = w.length();
        if(c - (len - 1) < 0) return false;
        for(int i = 0; i < len; i++)
        {
            if(!m[r][c-i].equals(w.substring(i,i+1))) return false;
        }
		return true;
	}

	public boolean checkUp(String w, int r, int c)
	{
        int len = w.length();
        if(r - (len - 1) < 0) return false;
        for(int i = 0; i < len; i++)
        {
            if(!m[r-i][c].equals(w.substring(i,i+1))) return false;
        }
		return true;
	}

	public boolean checkDown(String w, int r, int c)
    {
        int len = w.length();
        if(r + len > m.length) return false;
        for(int i = 0; i < len; i++)
        {
            if(!m[r+i][c].equals(w.substring(i,i+1))) return false;
        }
	    return true;
	}

	public boolean checkDiagUpRight(String w, int r, int c)
	{
        int len = w.length();
        if(r - (len - 1) < 0 || c + len > m[0].length) return false;
        for(int i = 0; i < len; i++)
        {
            if(!m[r-i][c+i].equals(w.substring(i,i+1))) return false;
        }
		return true;
	}

	public boolean checkDiagUpLeft(String w, int r, int c)
	{
        int len = w.length();
        if(r - (len - 1) < 0 || c - (len - 1) < 0) return false;
        for(int i = 0; i < len; i++)
        {
            if(!m[r-i][c-i].equals(w.substring(i,i+1))) return false;
        }
		return true;
	}

	public boolean checkDiagDownLeft(String w, int r, int c)
    {
        int len = w.length();
        if(r + len > m.length || c - (len - 1) < 0) return false;
        for(int i = 0; i < len; i++)
        {
            if(!m[r+i][c-i].equals(w.substring(i,i+1))) return false;
        }
		return true;
	}

	public boolean checkDiagDownRight(String w, int r, int c)
	{
        int len = w.length();
        if(r + len > m.length || c + len > m[0].length) return false;
        for(int i = 0; i < len; i++)
        {
            if(!m[r+i][c+i].equals(w.substring(i,i+1))) return false;
        }
		return true;
	}

    public String toString()
    {
        String out = "";
        for(int r = 0; r < m.length; r++)
        {
            for(int c = 0; c < m[0].length; c++)
            {
                out += m[r][c];
                if(c < m[0].length - 1) out += " ";
            }
            out += "\n";
        }
 		return out;
    }
}