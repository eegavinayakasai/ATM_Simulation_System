import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        // Create accounts
        Bank bank = new Bank();
        bank.addAccount(new Account("Vinayaka Sai", 1234, 10000));
        bank.addAccount(new Account("Harish", 1357, 9000));
        bank.addAccount(new Account("Satish", 2468, 8000));
        bank.addAccount(new Account("Gk", 1111, 7000));
        bank.addAccount(new Account("evs", 2222, 6000));

        Scanner sc = new Scanner(System.in);

        ATMState state = ATMState.IDLE;
        Account currentUser = null;
        boolean running = true;

        while (running) {

            switch (state) {

                // ---------------- IDLE ----------------
                case IDLE:
                    System.out.print("\nEnter PIN: ");
                    int pin = sc.nextInt();

                    currentUser = bank.getAccount(pin);

                    if (currentUser != null) {
                        System.out.println("Login successful");
                        state = ATMState.MENU;   // transition
                    } else {
                        System.out.println("Invalid PIN");
                    }
                    break;

                // ---------------- MENU ----------------
                case MENU:
                    System.out.println("\n---- ATM MENU ----");
                    System.out.println("1. Balance");
                    System.out.println("2. Withdraw");
                    System.out.println("3. Deposit");
                    System.out.println("4. Account Details");
                    System.out.println("5. Exit");
                    System.out.print("\nEnter your choice: ");
                    int choice = sc.nextInt();

                    switch (choice) {
                        case 1 -> state = ATMState.BALANCE;
                        case 2 -> state = ATMState.WITHDRAW;
                        case 3 -> state = ATMState.DEPOSIT;
                        case 4 -> state = ATMState.ACCOUNT_DETAILS;
                        case 5 -> state = ATMState.EXIT;
                        default -> System.out.println("Invalid choice");
                    }
                    break;

                // ---------------- BALANCE ----------------
                case BALANCE:
                    System.out.println("Current Balance: " + currentUser.getBalance());
                    System.out.print("Enter any number to return to menu: ");
                    sc.nextInt(); // wait for input
                    state = ATMState.MENU; // transition after input
                    break;

                // ---------------- WITHDRAW ----------------
                case WITHDRAW:
                    System.out.print("Enter amount to withdraw: ");
                    double withdrawAmt = sc.nextDouble();

                    if (withdrawAmt <= currentUser.getBalance()) {
                        // balance update
                        double newBalance = currentUser.getBalance() - withdrawAmt;

                        // simple workaround (since no setter used)
                        currentUser = new Account(
                                currentUser.getName(),
                                currentUser.getPin(),
                                newBalance
                        );
                        bank.addAccount(currentUser);

                        System.out.println("Please collect cash");
                    } else {
                        System.out.println("Insufficient balance");
                    }
                    System.out.print("Enter any number to return to menu: ");
                    sc.nextInt();
                    state = ATMState.MENU;
                    break;

                // ---------------- DEPOSIT ----------------
                case DEPOSIT:
                    System.out.print("Enter amount to deposit: ");
                    double depositAmt = sc.nextDouble();

                    double updatedBalance = currentUser.getBalance() + depositAmt;
                    currentUser = new Account(
                            currentUser.getName(),
                            currentUser.getPin(),
                            updatedBalance
                    );
                    bank.addAccount(currentUser);

                    System.out.println("Amount deposited successfully");
                    System.out.print("Enter any number to return to menu: ");
                    sc.nextInt();
                    state = ATMState.MENU;
                    break;

                // ---------------- ACCOUNT DETAILS ----------------
                case ACCOUNT_DETAILS:
                    System.out.print("Re-enter PIN to view account details: ");
                    int rePin = sc.nextInt();

                    if (rePin == currentUser.getPin()) {
                        System.out.println("\n---- ACCOUNT DETAILS ----");
                        System.out.println("Name    : " + currentUser.getName());
                        System.out.println("Balance : " + currentUser.getBalance());
                    } else {
                        System.out.println("Incorrect PIN");
                    }

                    System.out.print("Enter any number to return to menu: ");
                    sc.nextInt(); // pause

                    state = ATMState.MENU;
                    break;


                // ---------------- EXIT ----------------
                case EXIT:
                    System.out.println("Thank you for using ATM");
                    currentUser = null;
                    state = ATMState.IDLE;
                    running = false;
                    break;
            }
        }
        sc.close();
    }
}
