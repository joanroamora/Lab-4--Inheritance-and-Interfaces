package Homework4_3;

public class SalariedEmployee extends Employee {
    double weeklySalary;

    public SalariedEmployee(String firstName,String lastName,String socialSecurityNumber,double weeklySalary) {
        super(firstName,lastName,socialSecurityNumber);
        this.weeklySalary = weeklySalary;
    }

    public double getWeeklySalary() {
        return weeklySalary;
    }

    public void setWeeklySalary(double weeklySalary) {
        this.weeklySalary = weeklySalary;
    }

    @Override
    public double getPayment(){
        return getWeeklySalary();
    }

    @Override
    public String toString(){
        return this.getClass().getSimpleName() + "\nFirst Name:" + getFirstName() + "\nLast Name: " + getLastName() + "\nSocial Security Number : " + getSocialSecurityNumber() + "\nWeekly Salary :" +  weeklySalary ;
    }
}
