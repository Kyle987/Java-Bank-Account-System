import java.util.Scanner;

public class Bankaccount {
    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextInt()) {
                int value = scanner.nextInt();
                scanner.nextLine(); // consume leftover newline
                return value;
            }
            System.out.println("Please enter a valid whole number.");
            scanner.nextLine(); // discard invalid token
        }
    }

    private static void pause(Scanner scanner) {
        System.out.println("Press Enter to continue.");
        scanner.nextLine();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Hello user! What should I call you? : ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) {
            name = "User";
        }

        int cash;
        do {
            cash = readInt(scanner, "Hello, " + name + ", Enter your cash amount : ");
            if (cash < 0) {
                System.out.println("Starting balance cannot be negative.");
            }
        } while (cash < 0);

        String pass;
        do {
            System.out.print("Hello, " + name + ", Enter your Password : ");
            pass = scanner.nextLine();
            if (pass.isEmpty()) {
                System.out.println("Password cannot be empty.");
            }
        } while (pass.isEmpty());

        int choice;
        do {
            System.out.println("============= BANKING ACCOUNT SYSTEM =================");
            System.out.println("Please select your transaction below.");
            System.out.println("[1] Check Information");
            System.out.println("[2] Change Password");
            System.out.println("[3] Withdraw");
            System.out.println("[4] Deposit");
            System.out.println("[5] Log-out");
            System.out.println("======================================================");
            choice = readInt(scanner, "Choice: ");

            if (choice == 1) {
                System.out.println("Name: " + name);
                System.out.println("Balance: " + cash);
                System.out.println("Password: " + "*".repeat(pass.length()));
                pause(scanner);
            } else if (choice == 2) {
                System.out.print("Enter current password: ");
                String currentPass = scanner.nextLine();
                if (currentPass.equals(pass)) {
                    System.out.print("New password: ");
                    String newPass = scanner.nextLine();
                    if (!newPass.isEmpty()) {
                        pass = newPass;
                        System.out.println("Password updated!");
                    } else {
                        System.out.println("Password cannot be empty.");
                    }
                } else {
                    System.out.println("Incorrect current password.");
                }
                pause(scanner);
            } else if (choice == 3) {
                int amount = readInt(scanner, "Amount to withdraw: ");
                if (amount > 0 && amount <= cash) {
                    cash -= amount;
                    System.out.println("New balance: " + cash);
                } else {
                    System.out.println("Invalid or insufficient funds.");
                }
                pause(scanner);
            } else if (choice == 4) {
                int amount = readInt(scanner, "Amount to deposit: ");
                if (amount > 0) {
                    cash += amount;
                    System.out.println("New balance: " + cash);
                } else {
                    System.out.println("Invalid deposit amount.");
                }
                pause(scanner);
            } else if (choice == 5) {
                System.out.println("Logging out. Goodbye, " + name + "!");
            } else {
                System.out.println("Invalid option. Try again.");
                pause(scanner);
            }
        } while (choice != 5);

        scanner.close();
    }
}
