package QUESTION_4;

/**
 * Write a description of class CollegeApp here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class CollegeApp {
    public static void main(String[] args) {
        Teacher teacher = new Teacher(31, "Sanjay", 52000, "Science", 25000);
        Staff staff = new Staff(32, "Meena", 30000, 170, 250);

        System.out.println("College Name: " + Person.collegeName);
        System.out.println("\n--- Teacher Details ---");
        System.out.println("Annual Salary: Rs. " + teacher.calculateAnnualSalary());

        System.out.println("\n--- Staff Details ---");
        System.out.println("Salary: Rs. " + staff.calculateSalary());
    }
}
