package Homework4_3;

public class DriverClass {
    public static void main(String[] args) {
        Employee e1 = new CommissionEmployee("Juan","Guerra", "123678", 35, 300);
        Employee e2 = new HourlyEmployee("Maria", "Samper", "567123", 56, 23);
        Employee e3 = new SalariedEmployee("Miguel", "Medusa", "987345",350);
        Employee e4 = new BasePlusCommissionEmployee("Laura", "Mejia", "654789", 123, 134, 5124);
        Employee e5 = new BasePlusCommissionEmployee("Pedro", "Perez", "543765", 23, 78, 1245);

        Employee [] col = {e1,e2,e3,e4,e5};
        Employee [] outArr = findSalaryList(col,2000);
        for (Employee b:outArr){
            System.out.println(b.toString() + "\nPayment : " + b.getPayment() + "\n");

        }

    }
    public static Employee[] findSalaryList (Employee[] col, double salary) {
        if(col == null || col.length == 0){
            return new Employee[] {};
        }
        int count = 0;
        Employee[]output= new Employee[col.length];
        for (Employee a: col){
            if (a.getPayment() < salary){
               output[count]=a;
               count++;
            }
        }

        Employee[]output2= new Employee[count];

        for(int a =0; a<count; a++){
            output2[a] = output[a];
        }
        return output2;
    }

}
