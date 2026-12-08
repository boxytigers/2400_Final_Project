import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Scanner;

public class user {

    protected static String person = null;

    protected static int execution = 0;


    //Personal Inquiry Method
    protected static void personalInquiry(){

        System.out.println(transaction.userName + "'s personal Inquiry: ");

        System.out.println("UserId: " + transaction.userId);
        System.out.println();

        System.out.println("Current Balance: $" + transaction.balance);
        System.out.println();

        //Output new arrayList with that person's transaction history
        System.out.println("Transaction History: " );
        System.out.println(userMenu.bank.getOrDefault(person, new ArrayList<>()));
        
    }

    //General Inquiry Method
    protected static void generalInquiry(){
        System.out.println("General Inquiry: Bank Analytics: ");
        System.out.println();

        System.out.println("Total users: " + userMenu.bank.size()); //print total # of user objects/OR latest userId
        System.out.println();

        System.out.println("Total amount of transactions: " );
        //TODO: Finish this
    }

    //Method to create Account
    protected static void createAccount(Scanner keyboard){
        transaction.userId = userMenu.bank.size();
        transaction.userId++;

        keyboard.nextLine();

        System.out.println("To begin, please enter your name: ");
        transaction.userName = keyboard.nextLine();
                    
        System.out.println();

        //Set up initial balance
        System.out.println("Please enter the initial amount you would like to deposit within your new account: ");
        transaction.balance = keyboard.nextBigDecimal();

        //Create user
        String person = transaction.userName + transaction.userId;

        //create account
        transaction accInitializtion = new transaction(transaction.userName, transaction.userId, transaction.balance, transaction.recAcc, transaction.transactionId, transaction.amount, transaction.action);

        userMenu.bank.computeIfAbsent(person, t -> new ArrayList<>()).add(accInitializtion); //Adding new account to HashMap

        System.out.println();
        System.out.println("All set! Thank you for choosing us!");
        System.out.println("Your user Id is: " + transaction.userId); //just to check if User Id works properly
        System.out.println("Your account name is: " + person); 

        transaction.initialDecision = 5;
    }

    //Method to search for existing account
    protected static void findExistingAccount(Scanner keyboard){
        keyboard.nextLine(); 

        System.out.println("To begin, please enter your name: ");
        transaction.userName = keyboard.nextLine();

        System.out.println();

        System.out.println("For security purposes, Please enter your userId number: ");
        transaction.userId = keyboard.nextInt();

        String person = transaction.userName + transaction.userId;

        System.out.println();

        while(!userMenu.bank.containsKey(person)) //Look up account
        {
            System.out.println("This account does not exist, would you like to create a new one? 1) Yes or 2) No");
            transaction.initialDecision = keyboard.nextInt();

            if(transaction.initialDecision == 2){
                System.out.println();
                System.out.println("Sorry! You need an account to access this program.");
                returnHome(keyboard);
            }
            else if(transaction.initialDecision == 1){
                createAccount(keyboard);
            }
        }
    }

    //Method that calls withdraw method
    protected static void initializeWithDraw(Scanner keyboard){
        String person = transaction.userName + transaction.userId;

        System.out.println("Please enter the amount you would like to Withdraw: ");
        transaction.amount = keyboard.nextBigDecimal();

        //Iniitalize transaction Obj.
        transaction withDraw = new transaction(transaction.userName, transaction.userId, transaction.balance, transaction.recAcc, transaction.transactionId, transaction.amount, transaction.action);

        fundChange fundChange = new fundChange(); //Creates call to Class
        fundChange.fundChange(withDraw);
        
        //TODO: QUEUE
        //userMenu.queue.add(fundChange.fundChange(withDraw));

        //Add transaction to hashMap
        userMenu.bank.computeIfAbsent(person, t -> new ArrayList<>()).add(withDraw);

    }

    //Method that calls deposit method
    protected static void initializeDeposit(Scanner keyboard){
        String person = transaction.userName + transaction.userId;

        System.out.println("Please enter the amount you would like to Deposit: ");
        transaction.amount = keyboard.nextBigDecimal();

        //Iniitalize transaction Obj.
        transaction deposit = new transaction(transaction.userName, transaction.userId, transaction.balance, transaction.recAcc, transaction.transactionId, transaction.amount, transaction.action);

        fundChange fundChange = new fundChange(); 
        fundChange.fundChange(deposit);
                    
        //Add transaction to hashMap
        userMenu.bank.computeIfAbsent(person, t -> new ArrayList<>()).add(deposit);
    }

    //Method that calls transfer method
    protected static void initializeTransfer(Scanner keyboard){
        String person = transaction.userName + transaction.userId;

        System.out.println("Please enter the username of the recieving account: ");
        transaction.recAcc = keyboard.next();

        System.out.println("Please enter the amount you would like to transfer: ");
        transaction.amount = keyboard.nextBigDecimal();

        //Iniitalize transaction Obj.
        transaction transfer = new transaction(transaction.userName, transaction.userId, transaction.balance, transaction.recAcc, transaction.transactionId, transaction.amount, transaction.action);

        fundChange fundChange = new fundChange(); 
        fundChange.fundChange(transfer);
                    
        //Add transaction to hashMap
        userMenu.bank.computeIfAbsent(person, t -> new ArrayList<>()).add(transfer);

    }

    //Method containing Main Menu
    protected static void mainMenu(String person, Scanner keyboard){
        person = transaction.userName + transaction.userId;

        System.out.println();
        System.out.println("Welcome back " + transaction.userName + " !");
        System.out.println("Please enter one of the following numbers below for your transaction type: ");
        System.out.println("1) Withdrawal");
        System.out.println("2) Deposit");
        System.out.println("3) Transfer");
        System.out.println("4) Account Inquiry");
        System.out.println("5) Close Program");
        System.out.println("6) Return Home");
        transaction.action = keyboard.nextInt();

        System.out.println();

        user.executeAction(keyboard);

        System.out.println();
    }

    //Method containing home/start code
    protected static void returnHome(Scanner keyboard){
        System.out.println();
        System.out.println("===Welcome to the Banking Management System!===");

        System.out.println();

        System.out.println("Would you like to 1) create a new account or 2) access an existing account?");
        transaction.initialDecision = keyboard.nextInt();
        System.out.println();

        if(transaction.initialDecision == 1){
                //Generate and assign User ID based on list #, check user.java
                user.createAccount(keyboard);
        }
            //choice 2: access an existing account
        else if(transaction.initialDecision == 2){ //Check if they actually have an account
            //check if they have an account
            user.findExistingAccount(keyboard);
        }
    }

    //Method to prompt next Action
    protected static void nextAction(Scanner keyboard){
        System.out.println("To perform another action, please enter the number 1: ");
        transaction.action = keyboard.nextInt();

        System.out.println();

        if(transaction.action != 5){
            user.mainMenu(person, keyboard);
        }
    }

    //Method to initialize Action
    protected static void executeAction(Scanner keyboard){
        if(transaction.action == 1){
            user.initializeWithDraw(keyboard);
        }
        else if(transaction.action == 2){
            user.initializeDeposit(keyboard);
        }
        else if(transaction.action == 3){
            user.initializeTransfer(keyboard);
        }
        else if(transaction.action == 4){ //Questionable if users should be able to access general summary,implementing anyways since we can always remove it
            System.out.println("Would you prefer to make: 1) a general inquiry or 2) a personal inquiry?");
            transaction.action = keyboard.nextInt();

            if(transaction.action == 1){
                //output general inquiry
                System.out.println();
                user.generalInquiry();
            }
            else if(transaction.action == 2){
                //output personal inquiry
                System.out.println();
                user.personalInquiry();
            }
        }
    }
}