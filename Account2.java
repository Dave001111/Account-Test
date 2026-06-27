import java.util.Scanner;

public class Account2 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        
        Account account1 = new Account("David", 5000.0);

       
        System.out.println("Account Name: " + account1.getName());
        System.out.println("Balance: " + account1.getBalance());

        
        System.out.print("\nEnter a new account name: ");
        String newName = input.nextLine();
        account1.setName(newName);

        
        System.out.print("Enter deposit amount: ");
        double deposit = input.nextDouble();
        account1.deposit(deposit);

        
        System.out.println("\nNew Account Details");
        System.out.println("Account Name: " + account1.getName());
        System.out.println("Balance: " + account1.getBalance());

        
    }
}