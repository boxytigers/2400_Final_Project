import java.math.BigDecimal;
import java.util.*;

public class userMenu {

    //HashMap Creation
    protected static Map<user, List<transaction>> bank = new HashMap<>(); //(key, list)

    public static void main(String args[]){

        //Make a while loop so multiple users can go through user menu without resetting terminal
        //Ex: create a new account but wanting to make multiple transactions
        Scanner keyboard = new Scanner(System.in);

        System.out.println("===Welcome to the Banking Management System!===");

        System.out.println("To begin, please enter your name: ");
        transaction.userName = keyboard.next();

        System.out.println();

        System.out.println("Would you like to 1) create a new account or 2) access an existing account?");
        transaction.initialDecision = keyboard.nextInt();

        if(transaction.initialDecision == 1){
            //TODO: Generate and assign User ID based on list #, check user.java
            transaction.userId++;
            
            System.out.println();

            //Set up initial balance
            System.out.println("Please enter the initial amount you would like to deposit within your new account: ");
            transaction.balance = keyboard.nextBigDecimal();

            //create user
            user person = new user(transaction.userName, transaction.userId, transaction.balance); //initialize user

            //create account
            transaction accInitializtion = new transaction(transaction.userName, transaction.userId, transaction.balance, transaction.recAcc, transaction.transactionId, transaction.amount, transaction.action);

            bank.computeIfAbsent(person, t -> new ArrayList<>()).add(accInitializtion); //Adding new account to HashMap

            System.out.println();
            System.out.println("All set! Thank you for choosing us!");
            System.out.println("Your user Id is: " + transaction.userId);
        }
        //coice 2: access an existing account
        else if(transaction.initialDecision == 2){ //Check if they actually have an account
            //TODO: check if they have an account
            //are we getting acount by ID or by username?
            System.out.println("");

            if(!bank.containsKey(transaction.userName))
            {
                System.out.println("");
            }
        }

        System.out.println();
        System.out.println("Welcome back " + transaction.userName + " !");
        System.out.println("Please enter one of the following numbers below for your transaction type: ");
        System.out.println("1) Withdrawal");
        System.out.println("2) Deposit");
        System.out.println("3) Transfer");
        System.out.println("4) Account Inquiry");
        transaction.action = keyboard.nextInt();
        
        System.out.println();

        if(transaction.action == 1){
            System.out.println("Please enter the amount you would like to Withdraw: ");
            transaction.amount = keyboard.nextBigDecimal();
        }
        else if(transaction.action == 2){
            System.out.println("Please enter the amount you would like to Deposit: ");
            transaction.amount = keyboard.nextBigDecimal();
        }
        else if(transaction.action == 3){
            System.out.println("Please enter the user name of the recieving account: ");
            transaction.recAcc = keyboard.next();
        }
        else if(transaction.action == 4){ //Questionable if users should be able to access general summary,implementing anyways since we can always remove it
            System.out.println("Would you prefer to make a general or personal inquiry?");
            //CALL METHOD TO RUN AND OUTPUT INQUIRY
        }
    }

}
