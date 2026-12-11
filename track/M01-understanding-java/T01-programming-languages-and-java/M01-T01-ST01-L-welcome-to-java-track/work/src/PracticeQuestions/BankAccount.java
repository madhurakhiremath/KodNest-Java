package PracticeQuestions;

public class BankAccount {
    String accountHolderName;
    long accountNumber;
    double balance;

    void displayDetails() {
    System.out.println("Account Holder: " + accountHolderName);
    System.out.println("Account Number: " + accountNumber);
    System.out.println("Balance: " + balance);   
}
}
