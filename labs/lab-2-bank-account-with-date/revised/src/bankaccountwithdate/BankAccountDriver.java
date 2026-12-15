/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bankaccountwithdate;
import java.util.Scanner;

/**
 *
 * @author User
 */
public class BankAccountDriver {

    public static Scanner input;
    public static BankAccount[] accounts;

    public BankAccountDriver() {
        input = new Scanner(System.in);
    }
    public void getData() {
        // Initialize the array
        accounts = new BankAccount[5];
        accounts[0] = new BankAccount(1001, "Danny", "Vito", 'D', 3200.50f, new Date(7, 9, 2023));
        accounts[1] = new BankAccount(1002, "Md Alamgir", "Hossain", 'A', 6400.20f, new Date(13, 4, 2022));
        accounts[2] = new BankAccount(1003, "Moqsudul", "Hoque", 'M', 5576.57f, new Date(18, 1, 2022));
        accounts[3] = new BankAccount(1004, "Anish", "Chakma", 'A', 2200.15f, new Date(3, 2, 2021));
        accounts[4] = new BankAccount(1005, "Amara", "Butt", 'B', 36000.40f, new Date(8, 9, 2019));
    }
/**
 * This method will display option menu for user and ask for user input and return it.
 * @return 
 */
    public int showMenu() {
        System.out.println("----------------------------------");
        System.out.println("1.Display all Account");
        System.out.println("2.Display info for account by account number");
        System.out.println("3.Edit Information for account by account number");
        System.out.println("4.Deposit into account by account number");
        System.out.println("5.Withdraw from account by account number");
        System.out.println("6.Transfer from one account to another");
        System.out.println("7. Exit from Menu");
        System.out.println("--------------------------------");
        //to  call acceptNumberInBound method to return the number within bound
        return acceptNumberInBound("Please select an option between-", 1, 7);
    }

    /**
     *this method will check every option against user input and call the method as per.
     * @param choice
     */
    public void executeChoices(int choice) {
        if (choice == 1) {
            menuOption1();
        } else if (choice == 2) {
            menuOption2();
        } else if (choice == 3) {
            menuOption3();
        } else if (choice == 4) {
            menuOption4();
        } else if (choice == 5) {
            menuOption5();
        } else if (choice == 6) {
            menuOption6();
        } else if (choice == 7) {
            System.out.println("You are at the end of program, thank you.");
        } else {
            System.out.println("Invalid choice, Please input from 1 to 7");
        }
    }
    /**
     *this method will print all accounts information
     */
    public void menuOption1() {
        for (int i = 0; i < accounts.length; i++) {
            // to Check if the slot is not empty (null) before printing
            if (accounts[i] != null) {
                System.out.println("Account Number: " + accounts[i].getAccountNumber());
                System.out.println("Account Name:   " + accounts[i].getFirstName() + " " + accounts[i].getLastName());
                System.out.printf("Account Balance: %.2f", accounts[i].getBalance());//to print dollar balance upto 2 decimal point
                System.out.println("\n Last Transaction: " + accounts[i].getLastTransaction());
            }
        }
    }

    /**
     *this method will print account
     */
    public void menuOption2() {
        System.out.print("Enter Account Number: ");
        int id = input.nextInt();
        boolean found = false;
        
        for (int i = 0; i < accounts.length; i++) {
            // Check if account exists and the ID matches
            if (accounts[i] != null && accounts[i].getAccountNumber() == id) {
                System.out.println("Account Number: " + accounts[i].getAccountNumber());
                System.out.println("Account Name:   " + accounts[i].getFirstName() + " " + accounts[i].getLastName());
                System.out.printf("Account Balance: %.2f", accounts[i].getBalance());//to print dollar balance upto 2 decimal point
                System.out.println("\nLast Transaction: " + accounts[i].getLastTransaction());
                found = true;
            }
        }
        if (!found) {
            System.out.println("Account with ID " + id + " not found.");
        }
    }
/**
 * this method will provide to sub menu to user 
 * this method will edit account information
 */
    public void menuOption3() {
        // to show Submenu showing all existing accounts
        for (int i = 0; i < accounts.length; i++) {
            if (accounts[i] != null) {
                // to print a submenu for user containing all the accounts.
                System.out.println((i + 1) + "." + accounts[i].getAccountNumber() + ", " + accounts[i].getFirstName() + " " + accounts[i].getLastName());
            } else {
                System.out.println((i + 1) + "is not our account number");
            }
        }
        // call acceptNumberInBound to prompt user for a number between 1 and accounts.length (valid numbers of account in the array. 
        int choice = acceptNumberInBound(" Enter a number", 1, accounts.length);

        //to provide sub menu for fields, I did not use getNumberInBound method to get user input this block
        // as option 8 and 1-3 are from seperate range.
        System.out.println("\n Please choose an option to edit");
        System.out.println("1.First Name");
        System.out.println("2.Last Name");
        System.out.println("3.Middle Initial");
        System.out.println("8.Cancel");
        int choice2 = input.nextInt();

        // to handle the specific field edit
        if (choice2 == 1) {
            System.out.print("Enter new first name: ");
            accounts[choice - 1].setFirstName(input.next());
            System.out.println("First name updated.");
        } else if (choice2 == 2) {
            System.out.print("Enter new last name: ");
            accounts[choice - 1].setLastName(input.next());
            System.out.println("Last name updated.");
        } else if (choice2 == 3) {
            System.out.print("Enter new middle initial: ");
            accounts[choice - 1].setMiddleInit(input.next().charAt(0));
            System.out.println("Middle initial updated.");
        } else if (choice2 == 8) {
            System.out.println("Edit cancelled.");
        } else {
            System.out.println("Invalid field selection.");
        }
    }
/**
 * this method will do amount deposit into selected account
 */
    public void menuOption4() {
        System.out.print("Enter Account ID for Deposit: ");
        int id = input.nextInt();
        boolean found = false;
        // to check the validity of account number before deposit 
        for (int i = 0; i < accounts.length; i++) {
            if (accounts[i] != null && accounts[i].getAccountNumber() == id) {
                found = true;
                System.out.print("Enter Deposit Amount: ");
                float amt = input.nextFloat();
                
                // call getNumberInBound method to prompt user for day and month
                int day = acceptNumberInBound("Enter Day", 1, 31);
                int month = acceptNumberInBound("Enter Month", 1, 12);

                System.out.print("Enter Year: ");
                int year = input.nextInt();
                Date depositDate = new Date(day, month, year);

                if (accounts[i].deposit(amt, depositDate)) {
                    System.out.println("Deposit successful");
                } else {
                    System.out.println("Deposit amount must be more than 0.");
                }
            }
        }
        if (!found) {
            System.out.println("Account with ID " + id + " not found.");
        }
    }

    /**
     *This method will do withdrawal amount from selected account
     */
    public void menuOption5() {
        System.out.print("Enter Account ID for Withdrawal: ");
        int id = input.nextInt();
        boolean found = false;
        // to check if the account is in the array 
        for (int i = 0; i < accounts.length; i++) {
            if (accounts[i] != null && accounts[i].getAccountNumber() == id) {
                found = true;
                System.out.print("Enter Withdrawal Amount: ");
                float amt = input.nextFloat();
                // call getNumberInBound method to prompt user to get day and month
                int day = acceptNumberInBound("Enter Day", 1, 31);
                int month = acceptNumberInBound("Enter Month", 1, 12);

                System.out.print("Enter Year: ");
                int year = input.nextInt();

                Date withdrawalDate = new Date(day, month, year);
                accounts[i].withdraw(amt, withdrawalDate);
            }
        }
        if (!found) {
            System.out.println("Account with ID " + id + " not found.");
        }
    }

    /**
     *This method will transfer amount from sender account to receiving account
     */
    public void menuOption6() {
        System.out.print("Enter Sender Account ID: ");
        int senderId = input.nextInt();
        System.out.print("Enter Receiver Account ID: ");
        int receiverId = input.nextInt();

        BankAccount sender = null;
        BankAccount receiver = null;
        
        //to check the validity of sender account and receiver account 
        for (int i = 0; i < accounts.length; i++) {
            if (accounts[i] != null) {
                if (accounts[i].getAccountNumber() == senderId) {
                    sender = accounts[i];
                }
                if (accounts[i].getAccountNumber() == receiverId) {
                    receiver = accounts[i];
                }
            }
        }
        if (sender != null && receiver != null) {
            System.out.print("Enter Transfer Amount: ");
            float amt = input.nextFloat();
            // Call getNumberInBound method to prompt user to input day, month.
            int day = acceptNumberInBound("Enter Day", 1, 31);
            int month = acceptNumberInBound("Enter Month", 1, 12);
            
            // I did not use getNumberInBound method to prompt user for year, as year range is not given.
            System.out.print("Enter Year: ");
            int year = input.nextInt();
            Date transferDate = new Date(day, month, year);
            sender.transfer(amt, receiver, transferDate);
        } else {
            if (sender == null) {
                System.out.println("Sender account " + senderId + " not found.");
            }
            if (receiver == null) {
                System.out.println("Receiver account " + receiverId + " not found.");
            }
        }
    }

    /**
     * This method will accept only the number between given lower and upper
     * bounds.
     * this method is created to meet step4 requirement to check lower and upper bound
     * @param prompt text message to prompt
     * @param lower bound
     * @param upper bound
     * @return
     */
    public int acceptNumberInBound(String prompt, int lower, int upper) {
        int value = 0;
        boolean found = false;
        while (!found) {
            System.out.print(prompt + " (" + lower + "-" + upper + "): ");
            value = input.nextInt();
            input.nextLine();
            if (value >= lower && value <= upper) {
                found = true;
            } else {
                System.out.println("Please enter a number between " + lower + " and " + upper);
            }
        }
        return value;
    }
/**
 * BankAccountProram will start from here
 * @param args 
 */
    public static void main(String[] args) {
        BankAccountDriver accountInfo = new BankAccountDriver();
        accountInfo.getData();
        int choice;
// I used do-while loop to display the all options once ever if the condition false
        do {
            choice = accountInfo.showMenu();
            accountInfo.executeChoices(choice);
            // loop will exit when the user choice is exactly 7.
        } while (choice != 7);
        System.out.println("Thank you for using our BankAccount Application.");
    }

}
