
import java.util.*;
import java.io.*;

public class Project {

    static Scanner sc = new Scanner(System.in);
    static HashMap<Integer, Account> accounts = new HashMap<>();
    static int accNo = 54320;

    
    static class Account {

        int accountNumber;
        String name;
        int pin;
        double balance;

        ArrayList<String> history = new ArrayList<>();

        Account(int accountNumber, String name, int pin) {

            this.accountNumber = accountNumber;
            this.name = name;
            this.pin = pin;
            balance = 0;
        }

        void deposit(double amount) {

            balance += amount;
            history.add("Deposited Rs." + amount);
        }

        void withdraw(double amount) throws Exception {

            if(amount > balance) {
                throw new Exception("Insufficient Balance");
            }

            balance -= amount;

            history.add("Withdrawn Rs." + amount);
        }
    }

    public static void main(String[] args) {

        loadData();

        while(true) {

            System.out.println("\nBANK MANAGEMENT SYSTEM");

            System.out.println("1. Create Account");
            System.out.println("2. Login");
            System.out.println("3. Exit");

            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            switch(choice) {

                case 1:
                    createAccount();
                    break;

                case 2:
                    login();
                    break;

                case 3:
                    saveData();
                    System.out.println("Thank You");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }

    static void createAccount() {

        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Set PIN: ");
        int pin = sc.nextInt();

        Account acc = new Account(accNo, name, pin);

        accounts.put(accNo, acc);

        System.out.println("Account Created");
        System.out.println("Account Number: " + accNo);

        accNo++;
    }

    
    static void login() {

        System.out.print("Enter Account Number: ");
        int number = sc.nextInt();

        System.out.print("Enter PIN: ");
        int pin = sc.nextInt();

        if(accounts.containsKey(number)
                && accounts.get(number).pin == pin) {

            menu(accounts.get(number));
        }

        else {

            System.out.println("Invalid Details");
        }
    }

    static void menu(Account acc) {

        while(true) {

            System.out.println("\nWelcome " + acc.name);

            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Balance");
            System.out.println("4. History");
            System.out.println("5. Logout");

            int choice = sc.nextInt();

            switch(choice) {

                case 1:

                    System.out.print("Enter Amount: ");
                    double d = sc.nextDouble();

                    acc.deposit(d);

                    System.out.println("Money Deposited");

                    break;

                case 2:

                    try {

                        System.out.print("Enter Amount: ");
                        double w = sc.nextDouble();

                        acc.withdraw(w);

                        System.out.println("Money Withdrawn");

                    } catch(Exception e) {

                        System.out.println(e.getMessage());
                    }

                    break;

                case 3:

                    System.out.println("Balance: Rs." + acc.balance);

                    break;

                case 4:

                    for(String s : acc.history) {

                        System.out.println(s);
                    }

                    break;

                case 5:

                    saveData();

                    return;

                default:

                    System.out.println("Choice is Invalid ");
            }
        }
    }

    static void saveData() {

        try {

            FileWriter fw = new FileWriter("accounts.txt");
            

            for(Account a : accounts.values()) {

                fw.write(a.accountNumber + "," +
                        a.name + "," +
                        a.pin + "," +
                        a.balance + "\n");
            }

            fw.close();

        } catch(Exception e) {

            System.out.println("File Error");
        }
    }

    static void loadData() {

        try {

            File file = new File("accounts.txt");

            if(!file.exists()) {
                return;
            }

            BufferedReader br =
                    new BufferedReader(
                            new FileReader(file));

            String line;

            while((line = br.readLine()) != null) {

                String[] data = line.split(",");

                int number =
                        Integer.parseInt(data[0]);

                String name = data[1];

                int pin =
                        Integer.parseInt(data[2]);

                double balance =
                        Double.parseDouble(data[3]);

                Account acc =
                        new Account(number, name, pin);

                acc.balance = balance;

                accounts.put(number, acc);

                if(number >= accNo) {
                    accNo = number + 1;
                }
            }

            br.close();

        } catch(Exception e) {

            System.out.println("Error Loading File");
        }
    }
}
