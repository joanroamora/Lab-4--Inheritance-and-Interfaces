package Homework4_3;

import java.time.format.DateTimeFormatter;

public class HourlyEmployee extends Employee{
    double wage;
    double hours;

    public HourlyEmployee(String firstName, String lastName, String socialSecurityNumber, double wage, double hours) {
        super(firstName, lastName, socialSecurityNumber);
        this.wage = wage;
        this.hours = hours;
    }

    @Override
    public double getPayment(){
        return wage*hours;
    }

    @Override
    public String toString(){
        return this.getClass().getSimpleName() + "\nFirst Name:" + getFirstName() + "\nLast Name: " + getLastName() + "\nSocial Security Number : " + getSocialSecurityNumber() + "\nWage :" +  wage + "\nHours :" +  hours ;

    }
}
