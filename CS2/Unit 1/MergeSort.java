// © A+ Computer Science  -  www.apluscompsci.com
// Name -
// Date -
// Class -
// Lab  -

import static java.lang.System.*;
import java.util.Arrays;

public class MergeSort
{
    private static int passCount;

    public static void mergeSort(Comparable[] list)
    {
        passCount = 0;
        mergeSort(list, 0, list.length);
    }

    private static void mergeSort(Comparable[] array, int front, int back)
    {
        int mid = (front + back) / 2;
        if (mid == front) return;
        mergeSort(array, front, mid);
        mergeSort(array, mid, back);
        merge(array, front, back);
    }

    private static void merge(Comparable[] array, int front, int back)
    {
        Comparable[] temp = new Comparable[back - front];
        int i = front;
        int j = (front + back) / 2;
        int k = 0;
        int mid = j;

        while ( i < mid && j < back)
        {
            if (array[i].compareTo(array[j]) <= 0)
                temp[k++] = array[i++];
            else
                temp[k++] = array[j++];
        }

        while (i < mid)
            temp[k++] = array[i++];

        while (j < back)
            temp[k++] = array[j++];

        for (int t = 0; t < temp.length; t++)
            array[front + t] = temp[t];

        out.println("pass " + (passCount++) + " " + Arrays.toString(array));
    }
}
