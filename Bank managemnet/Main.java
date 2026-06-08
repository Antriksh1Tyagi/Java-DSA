import java.util.Scanner; 

public class Main { 
    public static void main(String[] args) { 
        Bank bank = new Bank(); 
        Scanner scanner = new Scanner(System.in); 
        int choice; 
        
        do { 
            System.out.println("\nBANK MANAGEMENT SYSTEM"); 
            System.out.println("1. Create Account"); 
            System.out.println("2. Deposit"); 
            System.out.println("3. Withdraw"); 
            System.out.println("4. Balance Enquiry"); 
            System.out.println("5. Exit"); 
            System.out.print("Enter choice: "); 
            choice = scanner.nextInt(); 
            
            switch (choice) { 
                case 1: 
                    System.out.print("Enter Account Number: "); 
                    int accNo = scanner.nextInt(); 
                    if (bank.findAccount(accNo) != null) { 
                        System.out.println("Account Number Already Exists!"); 
                        break; 
                    } 
                    System.out.print("Enter Name: "); 
                    String name = scanner.next(); 
                    System.out.print("Enter Initial Balance: "); 
                    double balance = scanner.nextDouble(); 
                    bank.addAccount(new Account(accNo, balance, name)); 
                    System.out.println("Account Created Successfully!"); 
                    break; 
                    
                case 2: 
                    System.out.print("Enter Account Number: "); 
                    int depAccNo = scanner.nextInt(); 
                    Account depAccount = bank.findAccount(depAccNo); 
                    if (depAccount != null) { 
                        System.out.print("Enter Deposit Amount: "); 
                        double depositAmount = scanner.nextDouble(); 
                        depAccount.deposit(depositAmount); 
                        System.out.println("Deposit Successful!"); 
                        System.out.println("Current Balance: " + depAccount.getBalance()); 
                    } else { 
                        System.out.println("Account Not Found!"); 
                    } 
                    break; 
                    
                case 3: 
                    System.out.print("Enter Account Number: "); 
                    int withAccNo = scanner.nextInt(); 
                    Account withAccount = bank.findAccount(withAccNo); 
                    if (withAccount != null) { 
                        System.out.print("Enter Withdrawal Amount: "); 
                        double withdrawAmount = scanner.nextDouble(); 
                        withAccount.withdraw(withdrawAmount); 
                        System.out.println("Current Balance: " + withAccount.getBalance()); 
                    } else { 
                        System.out.println("Account Not Found!"); 
                    } 
                    break; 
                    
                case 4: 
                    System.out.println("\n Balance Enquiry: "); 
                    System.out.print("Enter Account Number: "); 
                    int balAccNo = scanner.nextInt(); 
                    Account balAccount = bank.findAccount(balAccNo); 
                    if (balAccount != null) { 
                        System.out.println("Account Number: " + balAccount.getAccNo()); 
                        System.out.println("Account Name: " + balAccount.getName()); 
                        System.out.println("Current Balance: " + balAccount.getBalance()); 
                    } else { 
                        System.out.println("Account Not Found!"); 
                    } 
                    break; 
                    
                case 5: 
                    System.out.println("Thank You!"); 
                    break; 
                    
                default: 
                    System.out.println("Invalid Choice!"); 
            } 
        } while (choice != 5); 
        
        scanner.close(); 
    } 
}
