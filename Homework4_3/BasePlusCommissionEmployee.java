package Homework4_3;

public class BasePlusCommissionEmployee extends CommissionEmployee {
    double baseSalary;

    public BasePlusCommissionEmployee(String firstName,String lastName,String socialSecurityNumber,double comissionRate, double grossSales, double baseSalary) {
        super(firstName,lastName,socialSecurityNumber, comissionRate,grossSales);
        this.baseSalary = baseSalary;
    }

    @Override
    public double getPayment () {
        return baseSalary + (getGrossSales()*getComissionRate());
    }

    @Override
    public String toString(){
        return this.getClass().getSimpleName() + "\nFirst Name:" + getFirstName() + "\nLast Name: " + getLastName() + "\nSocial Security Number : " + getSocialSecurityNumber() + "\nComission rate :" +  getComissionRate() + "\nGross Sales: " +  getGrossSales() + "\n Base Salary :" + baseSalary ;

    }
}
