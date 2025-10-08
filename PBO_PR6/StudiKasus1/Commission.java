//********************************************************************
//  Commission.java
//
//  Represents an hourly employee who also earns a commission.
//********************************************************************

public class Commission extends Hourly {
    private double totalSales;
    private double commissionRate;

    //-----------------------------------------------------------------
    //  Sets up this commission employee with the specified information.
    //-----------------------------------------------------------------
    public Commission(String eName, String eAddress, String ePhone,
                        String socSecNumber, double rate, double commission) {
        super(eName, eAddress, ePhone, socSecNumber, rate);
        commissionRate = commission;
        totalSales = 0;
    }

    //-----------------------------------------------------------------
    //  Adds the specified sales to this employee's total.
    //-----------------------------------------------------------------
    public void addSales(double sales) {
        totalSales += sales;
    }

    //-----------------------------------------------------------------
    //  Computes and returns the pay for this commission employee.
    //-----------------------------------------------------------------
    @Override
    public double pay() {
        double hourlyPayment = super.pay();
        double commissionPayment = totalSales * commissionRate;
        totalSales = 0;
        return hourlyPayment + commissionPayment;
    }

    //-----------------------------------------------------------------
    //  Returns information about this employee as a string.
    //-----------------------------------------------------------------
    @Override
    public String toString() {
        String result = super.toString();
        result += "\nTotal Sales: " + totalSales;
        return result;
    }
}