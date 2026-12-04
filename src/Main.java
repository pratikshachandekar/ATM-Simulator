import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
                Scanner sc = new Scanner(System.in);
                ATM atm = new ATM();

                while (true) {
                    System.out.println("\n===== ATM MENU =====");
                    System.out.println("1. Create Account");
                    System.out.println("2. Check Balance");
                    System.out.println("3. Deposit Money");
                    System.out.println("4. Withdraw Cash");
                    System.out.println("5. Exit");
                    System.out.print("Enter your choice: ");

                    int choice = sc.nextInt();

                    switch (choice) {
                        case 1:
                            System.out.print("Enter Account Number: ");
                            int accNo = sc.nextInt();
                            sc.nextLine();

                            System.out.print("Enter Account Holder Name: ");
                            String name = sc.nextLine();

                            System.out.print("Set 4-digit PIN: ");
                            int pin = sc.nextInt();

                            System.out.print("Enter Initial Balance: ");
                            double balance = sc.nextDouble();

                            Account newAcc = new Account(accNo, name, balance,pin);
                            atm.createAccount(newAcc);
                            break;

                        case 2:
                            System.out.print("Enter Account Number: ");
                            int checkAccNo = sc.nextInt();
                            System.out.print("Enter PIN: ");
                            int checkPin = sc.nextInt();

                            Account foundAcc = atm.findAccount(checkAccNo);
                            if (foundAcc == null) {
                                System.out.println("Account not found!");
                            } else if (!foundAcc.verifyPin(checkPin)) {
                                System.out.println("Incorrect PIN!");
                            } else {
                                System.out.println("Available Balance: " + foundAcc.getBalance());
                            }
                            break;

                        case 3:
                            System.out.print("Enter Account Number: ");
                            int depAccNo = sc.nextInt();
                            Account depAcc = atm.findAccount(depAccNo);

                            if (depAcc == null) {
                                System.out.println("Account not found!");
                            } else {
                                System.out.print("Enter Amount to Deposit: ");
                                double depAmount = sc.nextDouble();
                                depAcc.deposit(depAmount);
                            }
                            break;

                        case 4:
                            System.out.print("Enter Account Number: ");
                            int withAccNo = sc.nextInt();
                            System.out.print("Enter PIN: ");
                            int withPin = sc.nextInt();
                            System.out.print("Enter Amount to Withdraw: ");
                            double withAmount = sc.nextDouble();

                            atm.withdrawCash(withAccNo, withPin, withAmount);
                            break;

                        case 5:
                            System.out.println("Thank you for using the ATM!");
                            sc.close();
                            return;

                        default:
                            System.out.println("Invalid choice! Please select 1-5.");
                    }
                }
            }
        }