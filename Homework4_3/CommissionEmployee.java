package Homework4_3;

public class CommissionEmployee extends Employee {
    private double grossSales;
    private double comissionRate;

    public CommissionEmployee(String firstName,String lastName,String socialSecurityNumber, double comissionRate, double grossSales) {
        super(firstName,lastName,socialSecurityNumber);
        this.comissionRate = comissionRate;
        this.grossSales = grossSales;
    }

    public double getGrossSales() {
        return grossSales;
    }

    public void setGrossSales(double grossSales) {
        this.grossSales = grossSales;
    }

    public double getComissionRate() {
        return comissionRate;
    }

    public void setComissionRate(double comissionRate) {
        this.comissionRate = comissionRate;
    }

    @Override
    public double getPayment () {
        return grossSales + ((comissionRate*100)*grossSales);
    }

    @Override
    public String toString(){
        return this.getClass().getSimpleName() + "\nFirst Name:" + getFirstName() + "\nLast Name: " + getLastName() + "\nSocial Security Number : " + getSocialSecurityNumber() + "\nComission Rate :" +  comissionRate + "\nGross Sales :" +  grossSales  ;
    }
}
