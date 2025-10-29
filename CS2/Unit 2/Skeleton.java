//(c) A+ Computer Science
//www.apluscompsci.com
//Name -

import static java.lang.System.*; 

public class Skeleton implements Monster
{
	//add instance variables
	private String name;
	private int size;	

	//add a constructor
	public Skeleton() {
		name = "";
		size = 0;
	}

	//add code to implement the Monster interface
	public Skeleton(String n, int s){
		name = n;
		size = s;
	}

	public int getHowBig() {
		return size;
	}

	public String getName(){
		return name;
	}

	public boolean isBigger(Monster other){
		return size > other.getHowBig();
	}

	public boolean isSmaller(Monster other){
		return size < other.getHowBig();
	}

	public boolean namesTheSame(Monster other){
		return name.equals(other.getName());
	}

	public void setName(String n){
		name = n;
	}

	public void setSize(int s){
		size = s;
	}

	public void grow() {
		size++;
	}

	//add a toString
	public String toString(){
		return name + " " + size;
	}
}