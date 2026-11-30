import java.util.Scanner;

public class SimpleATMSystem {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        double balance = 10000.0;
        char continueChoice;
        
        do {
            System.out.println("\n--- ATM MENU ---");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            
            System.out.print("Choose option: ");
            int choice = input.nextInt();
            
            switch (choice) {
                case 1:
                    System.out.println("Current Balance: " + balance);
                    break;
                    
                case 2:
                    System.out.print("Enter deposit amount: ");
                    double deposit = input.nextDouble();
                    balance = balance + deposit;
                    System.out.println("Updated Balance: " + balance);
                    break;
                    
                case 3:
                    System.out.print("Enter withdrawal amount: ");
                    double withdraw = input.nextDouble();
                    if (withdraw <= balance) {
                        balance = balance - withdraw;
                        System.out.println("Updated Balance: " + balance);
                    } else {
                        System.out.println("Insufficient balance!");
                    }
                    break;
                    
                default:
                    System.out.println("Invalid option!");
            }
            
            System.out.print("Do you want another operation? (y/n): ");
            continueChoice = input.next().charAt(0);
            
        } while (continueChoice == 'y' || continueChoice == 'Y');
        
        System.out.println("Thank you! Have a nice day.");
        
        input.close();
    }
}