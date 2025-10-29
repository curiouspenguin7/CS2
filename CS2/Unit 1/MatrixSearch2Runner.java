//(c) A+ Computer Science
//www.apluscompsci.com
//Name - 

import java.util.*;
import java.io.*; 

public class MatrixSearch2Runner
{
    public static void main(String[] args) throws Exception
    {
        MatrixSearch2 m1 = new MatrixSearch2(20, 15, 50);
        System.out.print(m1);
        System.out.println("Max Prime = " + m1.findMaxPrime());
        System.out.println();

        MatrixSearch2 m2 = new MatrixSearch2(15, 15, 75);
        System.out.print(m2);
        System.out.println("Max Prime = " + m2.findMaxPrime());
        System.out.println();

        MatrixSearch2 m3 = new MatrixSearch2(7, 7, 100);
        System.out.print(m3);
        System.out.println("Max Prime = " + m3.findMaxPrime());
    }
}