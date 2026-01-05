package QUESTION_2;

/**
 * Write a description of class Payroll here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Payroll {
    public static void main(String[] args) {
        PermanentEmployee pe = new PermanentEmployee(11, "Anita", 42000, 9000, 6000);
        ContractEmployee ce = new ContractEmployee(22, "Sunil", 1500, 25);

        System.out.println("--- Permanent Employee Details ---");
        pe.displayEmployee();
        System.out.println("Total Salary: Rs. " + pe.calculateTotalSalary());

        System.out.println("\n--- Contract Employee Details ---");
        ce.displayEmployee();
        System.out.println("Total Salary: Rs. " + ce.calculateTotalSalary());
    }
}
