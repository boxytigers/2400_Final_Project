//import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Scanner;

public class user {

    protected String person = null;

    protected static int execution = 0;

    //Personal Inquiry Method
    protected static void personalInquiry(){
        transaction t = new transaction();

        String person = t.getUserName() + t.getUserId();

        System.out.println(t.getUserName() + "'s personal Inquiry: ");

        System.out.println("UserId: " + t.getUserId());
        System.out.println();

        System.out.println("Current Balance: $" + t.getBalance());
        System.out.println();

        //Output new arrayList with that person's transaction history
        System.out.println("Transaction History: " );
        //System.out.println(userMenu.bank.get(person));

        String actionName = null;

        //How do we get it to print different neighbors
        //How do we get it to print the associated neighbors with the transactionId
        for(transaction history : userMenu.bank.getOrDefault(person, new ArrayList<>())){

            System.out.println(person + ":" + history);

            if(t.getAction() == 1) actionName = "withdrawal";
            if(t.getAction() == 2) actionName = "deposit";
            if(t.getAction() == 3) actionName = "transfer";

            System.out.println("User: " + person);
            System.out.println("Action: " + actionName); //fix 
            System.out.println("TransactionID: " + t.getTransactionId());
            System.out.println("Amount Modified: $" + t.getAmount());
            System.out.println("New Balance: $" + t.getBalance());
            System.out.println("Recieving Account: " + t.getRecAcc());
            System.out.println();
        }
    }
    

    //General Inquiry Method
    protected static void generalInquiry(){
        System.out.println("General Inquiry: Bank Analytics: ");
        System.out.println();

        System.out.println("Total users: " + userMenu.bank.size()); //print total # of user objects/OR latest userId
        System.out.println();

        //Size of queue is equivalent to amount of transactions since transactions make up queue
        System.out.println("Total amount of transactions: " + userMenu.queue.size());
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

        keyboard.nextLine();
        
        System.out.println("Now, please enter your account name: ");
        person = keyboard.nextLine();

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
        
        //TODO: QUEUE, fill the queue before executing
        userMenu.queue.add(() -> fundChange.fundChange(withDraw));

        //Add transaction to hashMap
        //userMenu.bank.computeIfAbsent(person, t -> new ArrayList<>()).add(withDraw);
    }

    //Method that calls deposit method
    protected static void initializeDeposit(Scanner keyboard){
        String person = transaction.userName + transaction.userId;

        System.out.println("Please enter the amount you would like to Deposit: ");
        transaction.amount = keyboard.nextBigDecimal();

        //Iniitalize transaction Obj.
        transaction deposit = new transaction(transaction.userName, transaction.userId, transaction.balance, transaction.recAcc, transaction.transactionId, transaction.amount, transaction.action);

        fundChange fundChange = new fundChange(); 

        userMenu.queue.add(() -> fundChange.fundChange(deposit));
                    
        //Add transaction to hashMap
        //userMenu.bank.computeIfAbsent(person, t -> new ArrayList<>()).add(deposit);
    }

    //Method that calls transfer method
    protected static void initializeTransfer(Scanner keyboard){
        String person = transaction.userName + transaction.userId;

        keyboard.nextLine();

        System.out.println("Please enter the username and userId of the recieving account. Ex: Leon Kennedy1: ");
        transaction.recAcc = keyboard.nextLine();

        System.out.println("Please enter the amount you would like to transfer: ");
        transaction.amount = keyboard.nextBigDecimal();

        //Iniitalize transaction Obj.
        transaction transfer = new transaction(transaction.userName, transaction.userId, transaction.balance, transaction.recAcc, transaction.transactionId, transaction.amount, transaction.action);

        fundChange fundChange = new fundChange(); 
        
        userMenu.queue.add(() -> fundChange.fundChange(transfer));

        //Add transaction to hashMap
        //userMenu.bank.computeIfAbsent(person, t -> new ArrayList<>()).add(transfer);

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
        System.out.println("4) General Inquiry");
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
        System.out.println("In order to continue, please enter the number 1: ");
        transaction.action = keyboard.nextInt();

        System.out.println();
    }

    //Method to initialize Action
    protected static void executeAction(Scanner keyboard){

        if(transaction.action == 1){
            transaction.transactionId++;
            user.initializeWithDraw(keyboard);
        }
        else if(transaction.action == 2){
            transaction.transactionId++;
            user.initializeDeposit(keyboard);
        }
        else if(transaction.action == 3){
            transaction.transactionId++;
            user.initializeTransfer(keyboard);
        }
        else if(transaction.action == 4){ //Questionable if users should be able to access general summary,implementing anyways since we can always remove it
                //output general inquiry
                System.out.println();
                user.generalInquiry();

        }
        else if(transaction.action == 6){
            returnHome(keyboard);
        }
        else if(transaction.action == 5){
            endProgram(keyboard);
        }
    }

    protected static void accountHistory(Scanner keyboard){
        System.out.println();
        System.out.println("All actions completed! Would you like to view your account history? Enter 1) Yes 2) No");
        transaction.summary = keyboard.nextInt();

        if(transaction.summary == 1){
            user.personalInquiry();
        }

        System.out.println();
    }

    protected static void endProgram(Scanner keyboard){
        System.out.println("Would you like to end the program? Enter 5 to complete action: ");
        transaction.action = keyboard.nextInt();
        transaction.exit = transaction.action;
    }
}