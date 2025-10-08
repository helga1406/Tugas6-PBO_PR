//********************************************************************
// Numbers.java
//
// Demonstrates selectionSort and insertionSort on integers.
//********************************************************************
import java.util.Scanner;
import java.util.Arrays;

public class Numbers {
    //-----------------------------------------------------------------
    // Reads in an array of integers, sorts them,
    // then prints them in sorted order.
    //-----------------------------------------------------------------
        public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("\nHow many integers do you want to sort? ");
        int size = scan.nextInt();

        Integer[] intList = new Integer[size];
        System.out.println("\nEnter the numbers...");
        for (int i = 0; i < size; i++)
            intList[i] = scan.nextInt();

        // === ASCENDING (Selection Sort) ===
        Integer[] ascList = intList.clone();
        Sorting.selectionSort(ascList);
        System.out.println("\nSorted (Ascending, Selection Sort):");
        System.out.println(Arrays.toString(ascList));

        // === DESCENDING (Insertion Sort) ===
        Integer[] descList = intList.clone();
        Sorting.insertionSort(descList);
        System.out.println("\nSorted (Descending, Insertion Sort):");
        System.out.println(Arrays.toString(descList));
    }
}
