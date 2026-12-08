import java.util.Scanner;

public class main {
    public static void main(String []args) {
        double balance = 1000;
        double amountDep = 0;
        double amountWith = 0;
        int pin = 0000;
        int a = 3;
        boolean running = true;

        double[] transactions = new double[100];
        int transactiontCount = 0;
        Scanner in = new Scanner(System.in);

        while (running) {
            System.out.println("Welcome, please input pin");
            int attemptPin = in.nextInt();

            if (attemptPin != pin) {
                a--;
                System.out.printf("Incorrect, %d attempts remaining\n", a);
                if (a == 0) {
                    return;
                }
                continue;
            }
            else {}
            System.out.println(displayMenu(balance));
            while (!in.hasNextInt()) {
                System.out.println("Invalid input. Please enter a number.");
                in.next();
            }
            
         
            int choice = in.nextInt();

            switch (choice) {
                case 1 -> System.out.printf("Your current balance is %.2f\n", balance);
                case 2 -> {
                    System.out.printf("How much would you like to deposit?\n");
                    amountDep = in.nextDouble();
                    balance = deposit(balance, amountDep, transactions, transactiontCount);
                }
                case 3 -> {
                    System.out.printf("How much would you like to withdrawl?\n");
                    amountWith = in.nextDouble();
                    balance = withdrawl(balance, amountWith, transactions, transactiontCount);
                }
                case 4 -> {
                    System.out.printf("Your current history is:\n");

                    for (int i = 0; i < transactiontCount; i++) {
                        if (transactions[i] > 0) {
                            System.out.printf("%d. Deposit: +$%.2f\n", 
                            i + 1, transactions[i]);
                     }
                    else {
                        System.out.printf("%d. Withdrawal: -$%.2f\n", 
                        i + 1, Math.abs(transactions[i]));
        }
    }
}
                case 5 -> {
                    System.out.printf("Thank you for banking with us\n");
                    running = false;
                }
                case 6 -> {
                    System.out.println("Please input pin");
                    int changeAttemptPin = in.nextInt();

                    if (changeAttemptPin != pin) {
                        a--;
                        System.out.printf("Incorrect, %d attempts remaining\n", a);
                        if (a == 0) {
                            return;
                        }
                     }
                    else if (changeAttemptPin == pin) {
                        System.out.printf("What would you like your new pin to be?\n");
                        pin = in.nextInt();
                        System.out.printf("Pin change to %d, restarting program\n", pin);
                    }
                }

                default -> System.out.printf("That is not an option, sorry\n");
            }
        }
    }

    public static String displayMenu(double balance) {
        return String.format("============================\n  PERSONAL BANKING SYSTEM\n============================\nV1.0\nCurrent Balance: %.2f\n 1. Check Balance\n 2. Deposit\n 3. Withdrawl\n 4. Transaction History\n 5. Close\n 6. Change Pin", balance);

    }

    public static double deposit(double balance, double amountDep, double[] transactions, int transactionCount) {
        if (amountDep == 0) {
            System.out.printf("Amount deposited must be atleast 1");
        }

        if (amountDep < 0) {
            System.out.printf("You canot deposit negative amounts, please use wtihdrawl feautre\n");
        }

        else {
             balance += amountDep;
             transactions[transactionCount] = amountDep;
             transactionCount++;

        }
        return balance;
    }

    public static double withdrawl(double balance, double amountWith, double[] transactions, int transactionCount) {
        if (amountWith > balance) {
            System.out.printf("We don't do overdraft, sorry\n");
        }

        else if (amountWith <= 0) {
            System.out.printf("Please withdrawl $1 or more\n");
        }
        else {
            balance -= amountWith;
            transactions[transactionCount] = -amountWith;
            transactionCount++;
        }
        return balance;
    
    }
}