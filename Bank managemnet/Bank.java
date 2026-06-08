import java.util.ArrayList;

public class Bank {

    private ArrayList<Account> accounts = new ArrayList<>();

    public void addAccount(Account account) {

        if (findAccount(account.getAccNo()) != null) {
            System.out.println("Account Number Already Exists!");
            return;
        }

        accounts.add(account);
        System.out.println("Account Created Successfully!");
    }

    public Account findAccount(int accNo) {
        for (Account account : accounts) {
            if (account.getAccNo() == accNo) {
                return account;
            }
        }
        return null;
    }

}