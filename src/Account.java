public class Account {
    // Define variables for account holder
    private int accountNumber;
    private String accountHolder;
    private double balance;
    private int pin;
    private boolean isBlocked;
    private double dailyWithdrawn;

    public Account(int accountNumber, String accountHolder, double balance, int pin){
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
        this.pin = pin;
        this.isBlocked = false;
        this.dailyWithdrawn = 0;

    }

    //getter and setter for account number
    public int getAccountNumber() {
        return accountNumber;
    }
    public void setAccountNumber(int accountNumber){
        this.accountNumber = accountNumber;
    }


     // getter and setter for accountholder
    public String getAccountHolder() {
        return accountHolder;
    }
    public void setAccountHolder(String accountHolder){
        this.accountHolder = accountHolder;
    }

    //getter and setter for pin

    public int getPin() {
        return pin;
    }


    // getter and setter for balance
    public double getBalance() {
        return balance;
    }


    public boolean isBlocked() {
        return isBlocked;
    }
    public void setBlocked(boolean blocked){
        this.isBlocked = blocked;
    }

    public double getDailyWithdrawn() {
        return dailyWithdrawn;
    }

    public boolean verifyPin(int enterPin){
        if(this.pin == enterPin){
            return true;
        }
        else{
            return false;
        }
    }
    public boolean deposit(double amount){
        if(amount > 0){
            this.balance += amount;
            return true;
        }
        else{
            return false;
        }
    }
    public boolean withdraw(double amount){
        if(amount > 0 && amount <= this.balance) {
            this.balance -= amount;
            this.dailyWithdrawn += amount;
            return true;
        }
        else{
            return  false;
        }
    }
}
