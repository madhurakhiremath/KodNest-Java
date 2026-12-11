package PracticeQuestions;

public class BankAccountMain {
    public static void main(String[] args){
        BankAccount acc1 = new BankAccount();
        acc1.accountHolderName = "Madhu";
        acc1.accountNumber = 1237894560L;
        acc1.balance = 250000.50;

        acc1.displayDetails();
    }
}
