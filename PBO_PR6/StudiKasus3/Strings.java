//********************************************************************
// Strings.java
//
// Demonstrates insertion sort on an array of strings.
//********************************************************************
import java.util.Scanner;
import java.util.Arrays;

public class Strings {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("\nHow many strings do you want to sort? ");
        int size = scan.nextInt();
        scan.nextLine(); // clear newline

        String[] strList = new String[size];
        System.out.println("\nEnter the strings...");
        for (int i = 0; i < size; i++)
            strList[i] = scan.nextLine();

        // === ASCENDING ===
        String[] ascList = strList.clone();
        Sorting.selectionSort(ascList);
        System.out.println("\nSorted (Ascending, Selection Sort):");
        System.out.println(Arrays.toString(ascList));

        // === DESCENDING ===
        String[] descList = strList.clone();
        Sorting.insertionSort(descList);
        System.out.println("\nSorted (Descending, Insertion Sort):");
        System.out.println(Arrays.toString(descList));
    }
}