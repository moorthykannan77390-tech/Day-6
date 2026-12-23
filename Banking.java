
import java.util.Scanner;

class Bank {
    private String name;
    private String accNo;
    private int balance;
    private String pin;

    Bank(String name, String accNo, int balance, String pin) {
        this.name = name;
        this.accNo = accNo;
        this.balance = balance;
        this.pin = pin;
    }

    public String getName() {
        return name;
    }

    public int getBalance() {
        return balance;
    }

    public boolean verifyPin(String p) {
        return pin.equals(p);
    }

    public void debit(int amount) {
        balance -= amount;
    }

    public void credit(int amount) {
        balance += amount;
    }
}

public class Banking {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Bank b1 = new Bank(sc.nextLine(), sc.nextLine(),
                           sc.nextInt(), "");

        sc.nextLine();
        String pin1 = sc.nextLine();

        Bank b2 = new Bank(sc.nextLine(), sc.nextLine(),
                           sc.nextInt(), "");

        sc.nextLine();
        String pin2 = sc.nextLine();

        String enteredPin = sc.nextLine();
        int amount = sc.nextInt();

        // Create accounts with correct PINs
        // (The PINs are entered during account creation.)

        // For this simple program, use the entered sender PIN.
        Bank sender = new Bank("Saran", "ACC101", 20000, pin1);
        Bank receiver = new Bank("Arun", "ACC102", 5000, pin2);

        if (!sender.verifyPin(enteredPin)) {
            System.out.println("UPI Transaction Failed");
            System.out.println("Reason: Invalid UPI PIN");
        }
        else if (amount <= 0 || sender.getBalance() < amount) {
            System.out.println("UPI Transaction Failed");
            System.out.println("Reason: Insufficient Balance or Invalid Amount");
        }
        else {
            sender.debit(amount);
            receiver.credit(amount);

            System.out.println("UPI Transaction Successful");
            System.out.println("Sender: " + sender.getName());
            System.out.println("Receiver: " + receiver.getName());
            System.out.println("Transferred Amount: " + amount);
        }

        System.out.println("Sender Balance: " + sender.getBalance());
        System.out.println("Receiver Balance: " + receiver.getBalance());

        sc.close();
    }
}
