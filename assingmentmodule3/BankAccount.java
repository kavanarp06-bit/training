package assingmentmodule3;

public class BankAccount {


        int accountNumber;
        double balance;

        void deposit(double amount) {
            balance += amount;
        }

        void withdraw(double amount) {
            balance -= amount;
        }

        void display() {
            System.out.println(accountNumber + " " + balance);
        }

        public static void main(String[] args) {
            BankAccount b = new BankAccount();
            b.accountNumber = 12345;
            b.deposit(1000);
            b.withdraw(200);
            b.display();
        }
    }

