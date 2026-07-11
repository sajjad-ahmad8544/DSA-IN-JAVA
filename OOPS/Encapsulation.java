public class Encapsulation {
    public static void main(String[] args) {
        BankAccount acc = new BankAccount(5000);

        acc.deposit(2000);
        acc.withdraw(1000);

        System.out.println("Balance: " + acc.getBalance());
    }
}

class BankAccount{
    private double balance;  // encapsulation

    public BankAccount(double balance){
        this.balance = balance;
    }

    public double getBalance(){
        return balance;
    }

    public void deposit(double amount){
        if(amount > 0){
            balance += amount;
        }
    }

    public void withdraw(double amount){
        if(amount > 0 && amount <= balance){
            balance -= amount;
        }
    }
}
