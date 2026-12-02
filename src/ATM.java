import java.util.*;
public class ATM {
    private Account[] accounts = new Account[100];
    private int accountCount;
    private double atmCashAvailable;
    private double dailyLimit;

    public ATM(){
        this.accountCount = 0;
        this.atmCashAvailable =50000;
        this.dailyLimit = 20000;
    }
    public void createAccount(Account acc){
        if(accountCount < accounts.length){
            accounts[accountCount] = acc;
            accountCount ++;
            System.out.println("Account Added Successfully. ");
        }
        else{
            System.out.println("ATM database is full.");
        }
    }
    public Account findAccount(int accNo){
        for(int i = 0; i< accountCount; i++){
            if(accounts[i].getAccountNumber() == accNo){
                return accounts[i];
            }
        }
        return null;
    }
    public void withdrawCash(int accNo, int pin, double amount) {
        Account acc = findAccount(accNo);
        if (acc == null) {
            System.out.println("Account not found!");
            return;
        }
        if (!acc.verifyPin(pin)) {
            System.out.println("Incorrect PIN!");
            return;
        }
        if (amount > dailyLimit) {
            System.out.println("Amount exceeds daily withdrawal limit!");
            return;
        }
        if (amount > atmCashAvailable) {
            System.out.println("ATM does not have sufficient cash!");
            return;
        }
        if (acc.withdraw(amount)) {
            atmCashAvailable -= amount;
            System.out.println("Please collect your cash: " + amount);
        }
    }
    

}
