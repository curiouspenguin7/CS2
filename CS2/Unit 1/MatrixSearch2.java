//(c) A+ Computer Science
//www.apluscompsci.com
//Name - 

import java.util.*;
import java.io.*; 

public class MatrixSearch2
{
    private int[][] mat;

    public MatrixSearch2( int rows, int cols, int upper )
    {
        mat = new int[rows][cols];
        Random rng = new Random();
        for(int r = 0; r < rows; r++)
        {
            for(int c = 0; c < cols; c++)
            {
                mat[r][c] = rng.nextInt(upper) + 1;
            }
        }
    }

	/*
	 *findMaxPrime() will return the prime that has the largest surrounding sum
	 */
    public int findMaxPrime( )
    {
        int bestPrime = -1;
        int bestSum = Integer.MIN_VALUE;

        for(int r = 0; r < mat.length; r++)
        {
            for(int c = 0; c < mat[0].length; c++)
            {
                int val = mat[r][c];
                if(isPrime(val))
                {
                    int surrSum = getCountRndCell(r, c);
                    if(surrSum > bestSum)
                    {
                        bestSum = surrSum;
                        bestPrime = val;
                    }
                    else if(surrSum == bestSum && val > bestPrime)
                    {
                        bestPrime = val;
                    }
                }
            }
        }
        return bestPrime;
    }

	public int getCountRndCell( int r, int c)
	{
		int cnt = 0;
        for(int dr = -1; dr <= 1; dr++)
        {
            for(int dc = -1; dc <= 1; dc++)
            {
                int nr = r + dr;
                int nc = c + dc;
                if(!(dr == 0 && dc == 0))
                {
                    if(inBounds(nr, nc))
                    {
                        cnt += mat[nr][nc];
                    }
                }
            }
        }
		return cnt;
	}

	private boolean inBounds( int r, int c)
	{
		return r >= 0 && r < mat.length && c >= 0 && c < mat[0].length;
	}

    private boolean isPrime( int num )
    {
    	if(num <= 1) return false;
        int d = 2;
        while(d * d <= num)
        {
            if(num % d == 0) return false;
            d++;
        }
        return true;
    }

    public String toString()
    {
 		String out = "";
        for(int r = 0; r < mat.length; r++)
        {
            for(int c = 0; c < mat[0].length; c++)
            {
                out += mat[r][c];
                if(c < mat[0].length - 1) out += " ";
            }
            out += "\n";
        }
 		return out;
    }
}