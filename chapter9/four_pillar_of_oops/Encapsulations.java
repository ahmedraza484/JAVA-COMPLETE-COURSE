package chapter9.four_pillar_of_oops;

class BankAccount {
    private double balance;

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
        }
    }

}

public class Encapsulations {
    void main(String[] args) {
        BankAccount bankAccount = new BankAccount();

        bankAccount.deposit(3000);
        bankAccount.withdraw(400);
        System.out.println(bankAccount.getBalance());
    }
}
