package Level2;

public class Bank {
    String accountHolder;
    double balance;

    void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited Amount: " + amount);
    }

    void displayUpdatedBalance() {
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Balance: " + balance);     
    }

    public static void main(String[] args){
        Bank b1 = new Bank();
        b1.accountHolder = "Madhu";
        b1.balance = 50000.00;
        b1.deposit(5000.00);
        b1.displayUpdatedBalance();
    }
}
