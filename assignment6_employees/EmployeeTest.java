package assignment6_employees;

public class EmployeeTest {

    public static void main(String[] args) {

        SalariedEmployee emp1 = new SalariedEmployee(600000);
        ContractEmployee emp2 = new ContractEmployee(500, 40);

        System.out.println("Monthly salary of salaried employee: " + emp1.calculatePay());
        System.out.println("Total pay of contract employee: " + emp2.calculatePay());
    }
}
