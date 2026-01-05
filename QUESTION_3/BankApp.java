package QUESTION_3;

/**
 * Write a description of class BankApp here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class BankApp {
    public static void main(String[] args) {
        SavingAccount sa = new SavingAccount(201, "Prakash", 18000, 6.5);
        CurrentAccount ca = new CurrentAccount(202, "Manisha", 8000, 2500);

        System.out.println("--- Saving Account Operations ---");
        sa.deposit(2000);
        System.out.println("Current Balance: Rs. " + sa.getBalance());
        System.out.println("Interest: Rs. " + sa.calculateInterest());

        System.out.println("\n--- Current Account Operations ---");
        ca.deposit(1500);
        System.out.println("Current Balance: Rs. " + ca.getBalance());
        ca.withdraw(6000);
        System.out.println("Current Balance: Rs. " + ca.getBalance());
        ca.withdraw(2000);
        System.out.println("Current Balance: Rs. " + ca.getBalance());
    }
}
