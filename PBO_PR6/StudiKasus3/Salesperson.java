//********************************************************************
// Salesperson.java
//
// Represents a sales person who has a first name, last name,
// and total number of sales.
//********************************************************************
public class Salesperson implements Comparable {
    private String firstName, lastName;
    private int totalSales;

    //--------------------------------------------------------------
    // Constructor
    //--------------------------------------------------------------
    public Salesperson(String first, String last, int sales) {
        firstName = first;
        lastName = last;
        totalSales = sales;
    }

    //--------------------------------------------------------------
    // Returns the sales person as a string.
    //--------------------------------------------------------------
    public String toString() {
        return lastName + ", " + firstName + "\t" + totalSales;
    }

    //--------------------------------------------------------------
    // Returns true if two salespeople have the same name.
    //--------------------------------------------------------------
    public boolean equals(Object other) {
        return (lastName.equals(((Salesperson) other).getLastName()) &&
                firstName.equals(((Salesperson) other).getFirstName()));
    }

    //--------------------------------------------------------------
    // compareTo: order based on total sales
    // (name breaks tie: last, then first)
    //--------------------------------------------------------------
    @Override
    public int compareTo(Object other) {
        Salesperson sp = (Salesperson) other;
        int result;

        // Urutkan berdasarkan totalSales menurun (descending)
        if (this.totalSales > sp.getSales())
            result = -1;  // lebih besar = tampil duluan
        else if (this.totalSales < sp.getSales())
            result = 1;   // lebih kecil = di belakang
        else
            // Kalau totalSales sama, urutkan nama belakang secara reverse alphabetical
            result = sp.getLastName().compareTo(this.lastName);

        return result;
    }

    //--------------------------------------------------------------
    // Accessors
    //--------------------------------------------------------------
    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public int getSales() {
        return totalSales;
    }
}
