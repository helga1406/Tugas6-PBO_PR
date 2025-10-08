//********************************************************************
// WeeklySales.java
//
// Sorts the sales staff in descending order by sales.
//********************************************************************
public class WeeklySales {
    public static void main(String[] args) {
        Salesperson[] salesStaff = {
            new Salesperson("Jane", "Jones", 3000),
            new Salesperson("Daffy", "Duck", 4935),
            new Salesperson("James", "Jones", 3000),
            new Salesperson("Dick", "Walter", 2800),
            new Salesperson("Don", "Trump", 1570),
            new Salesperson("Jane", "Black", 3000),
            new Salesperson("Harry", "Taylor", 7300),
            new Salesperson("Andy", "Adams", 5000),
            new Salesperson("Jim", "Doe", 2850),
            new Salesperson("Walt", "Smith", 3000)
        };

        // === ASCENDING (Selection Sort) ===
        Salesperson[] ascStaff = salesStaff.clone();
        Sorting.selectionSort(ascStaff);
        System.out.println("\nSorted (Ascending, Selection Sort):");
        for (Salesperson s : ascStaff)
            System.out.println(s);

        // === DESCENDING (Insertion Sort) ===
        Salesperson[] descStaff = salesStaff.clone();
        Sorting.insertionSort(descStaff);
        System.out.println("\nSorted (Descending, Insertion Sort):");
        for (Salesperson s : descStaff)
            System.out.println(s);
    }
}