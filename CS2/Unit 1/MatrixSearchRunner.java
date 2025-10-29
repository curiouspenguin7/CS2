//(c) A+ Computer Science
//www.apluscompsci.com
//Name -

import java.util.*;
import java.io.*;

public class MatrixSearchRunner {
    public static void main(String[] args) throws Exception {
        runCase(20, 20, 25);
        runCase(10, 10, 50);
        runCase(7, 7, 100);
    }

    private static void runCase(int rows, int cols, int upper) {
        MatrixSearch ms = new MatrixSearch(rows, cols, upper);
        System.out.println(ms); // assumes MatrixSearch.toString() prints the matrix
        System.out.println("Odd count = " + ms.countOdds());
        System.out.println("Even count = " + ms.countEvens());
        System.out.println("Prime count = " + ms.countPrimes());
    }
}