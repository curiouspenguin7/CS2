//(c) A+ Computer Science
//www.apluscompsci.com
//Name -

import java.awt.Graphics;
import java.awt.Color;
import java.awt.Font;

public class Grid
{
	private Cell[][] grid;
	
	public Grid()
	{
		setSize(0,0);
	}

	public Grid(int rows, int cols)
	{
		setSize(rows, cols);
	}

	public void setSize(int rows, int cols)
	{
		if(rows < 0) rows = 0;
		if(cols < 0) cols = 0;
		grid = new Cell[rows][cols];
	}

	public void setSpot(int row,int col, Cell val)
	{
		grid[row][col] = val;
	}
	
	public Cell getSpot(int row, int col)
	{
		return grid[row][col];
	}
	
	public int getNumRows()
	{
		return grid == null ? 0 : grid.length;
	}
	
	public int getNumCols()
	{
		return (grid == null || grid.length == 0) ? 0 : grid[0].length;
	}

	public boolean drawGrid(Graphics window)
	{
		boolean full = true;
		
		for(int r=0; r<grid.length; r++)
		{
			for(int c=0; c<grid[r].length; c++)
			{
				Cell cur = grid[r][c];

				if(cur != null)
				{
					cur.draw(window);
				}
				else
				{
					full = false;
				}
			}
		}
		return full;
	}
	
	public String toString()
	{
		String output = "";
		for(int r=0; r<getNumRows(); r++)
		{
			for(int c=0; c<getNumCols(); c++)
			{
				output += (grid[r][c] == null ? "null" : grid[r][c].toString());
				if(c < getNumCols()-1) output += " ";
			}
			output += "\n";
		}
		return output;
	}
}
