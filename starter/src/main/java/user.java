//import java.math.BigDecimal;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Scanner;

public class user {

    protected String person = null;
    protected static int execution = 0;
    transaction transaction = new transaction();  //create an instant of class transaction
    //KEPT ALL METHODS STATIC. This means the methods take in a transaction object 
    //potential issue: flexibility might be down. also, the program might overwrite previous value (same issue we had before)?

    //Personal Inquiry Method
    protected void personalInquiry(transaction transaction){        
        String person = transaction.getUserName() + transaction.getUserId();

        System.out.println("------------------------------------------------");
        System.out.println("=== " + transaction.getUserName() + "'s Personal Inquiry ===");

        System.out.println("UserId: " + transaction.getUserId());
        System.out.println();

        System.out.println("Current Balance: $" + userMenu.balances.get(person));
        System.out.println();

        //Output new arrayList with that person's transaction history
        System.out.println("*** Transaction History ***" );
        System.out.println("created hashmap is: " + userMenu.bank); //addresses
        System.out.println("the transaction is: " + transaction);

        //System.out.println(userMenu.bank.get(person));

        String actionName = null;

        //How do we get it to print different neighbors
        //How do we get it to print the associated neighbors with the transactionId
        for(transaction history : userMenu.bank.getOrDefault(person, new ArrayList<>())){
            System.out.println(person + ":" + history);

            if(history.getAction() == 1) actionName = "withdrawal";
            if(history.getAction() == 2) actionName = "deposit";
            if(history.getAction() == 3) actionName = "transfer";

            System.out.println("User: " + person);
            System.out.println("Action: " + actionName);    //fix 
            System.out.println("TransactionID: " + history.getTransactionId());
            System.out.println("Amount Modified: $" + history.getAmount());
            System.out.println("New Balance: $" + history.getBalance());
            System.out.println("Recieving Account: " + history.getRecAcc());
            System.out.println();
        }
        System.out.println("------------------------------------------------");
    }
    

    //General Inquiry Method
    protected void generalInquiry(){
        System.out.println("General Inquiry: Bank Analytics: ");
        System.out.println();

        System.out.println("Total users: " + userMenu.bank.size()); //print total # of user objects/OR latest userId
        System.out.println();

        //Size of queue is equivalent to amount of transactions since transactions make up queue
        System.out.println("Total amount of transactions: " + userMenu.queue.size());
    }

    //Method to create Account
    protected void createAccount(Scanner keyboard, transaction transaction){
        //transaction.userId = userMenu.bank.size();
        transaction.setUserId(userMenu.bank.size());
        //transaction.userId++;
        transaction.setUserId( transaction.getUserId() + 1);

        keyboard.nextLine();

        System.out.println("To begin, please enter your name: ");
        //transaction.userName = keyboard.nextLine();
        transaction.setUserName(keyboard.nextLine());
                    
        System.out.println();

        //Create user
        String person = transaction.getUserName() + transaction.getUserId();

        //Set up initial balance
        System.out.println("Please enter the initial amount you would like to deposit within your new account: ");
        BigDecimal initialDeposit = keyboard.nextBigDecimal(); 

        //transaction.balance = keyboard.nextBigDecimal();
        userMenu.balances.put(person, initialDeposit);

        //create account
        transaction accInitializtion = new transaction(transaction.getUserName(), transaction.getUserId(), initialDeposit, transaction.getRecAcc(), transaction.getTransactionId(), transaction.getAmount(), transaction.getAction());

        userMenu.bank.computeIfAbsent(person, t -> new ArrayList<>()).add(accInitializtion); //Adding new account to HashMap

        System.out.println();
        System.out.println("All set! Thank you for choosing us!");
        System.out.println("Your user Id is: " + transaction.getUserId()); //just to check if User Id works properly
        System.out.println("Your account name is: " + person); 

        //transaction.initialDecision = 5;
        transaction.setInitialDecision(5);
    }

    //Method to search for existing account
    protected void findExistingAccount(Scanner keyboard, transaction transaction){
        keyboard.nextLine(); 

        System.out.println("To begin, please enter your name: ");
        transaction.setUserName(keyboard.nextLine());
        System.out.println();

        System.out.println("For security purposes, Please enter your userId number: ");
        //transaction.userId = keyboard.nextInt();
        transaction.setUserId(keyboard.nextInt());

        //String person = transaction.userName + transaction.userId;
        String person = transaction.getUserName() + transaction.getUserId();

        keyboard.nextLine();
        
        System.out.println("Now, please enter your account name: ");
        person = keyboard.nextLine();

        System.out.println();

        while(!userMenu.bank.containsKey(person)) //Look up account
        {
            System.out.println("This account does not exist, would you like to create a new one? 1) Yes or 2) No");
            //transaction.initialDecision = keyboard.nextInt();
            transaction.setInitialDecision(keyboard.nextInt());

            if(transaction.getInitialDecision() == 2){
                System.out.println();
                System.out.println("Sorry! You need an account to access this program.");
                returnHome(keyboard, transaction);      //Questionable: passes in transaction obj, idk how that will mutate transaction
            }
            else if(transaction.getInitialDecision() == 1){
                createAccount(keyboard, transaction);   //Questionable: same thing here
            }
        }
    }

    //Method containing Main Menu
    protected void mainMenu(String person, Scanner keyboard, transaction transaction){
        person = transaction.getUserName() + transaction.getUserId();

        System.out.println();
        System.out.println("Welcome back " + transaction.getUserName() + "!");
        System.out.println("Please enter one of the following numbers below for your transaction type: ");
        System.out.println("1) Withdrawal");
        System.out.println("2) Deposit");
        System.out.println("3) Transfer");
        System.out.println("4) General Inquiry");
        System.out.println("5) Close Program");
        System.out.println("6) Return Home");
        transaction.setAction(keyboard.nextInt());

        System.out.println();

        executeAction(keyboard, transaction);  //sets the desired action of user

        System.out.println();
    }

    //Method that calls withdraw method
    protected void initializeWithDraw(Scanner keyboard, transaction transaction){
        String person = transaction.getUserName() + transaction.getUserId();

        System.out.println("Please enter the amount you would like to Withdraw: ");
        //transaction.amount = keyboard.nextBigDecimal();
        transaction.setAmount(keyboard.nextBigDecimal());

        //Iniitalize transaction Obj.
        //this creates a copy of the current values into withDraw of transaction object type
        //the problem rn is that this is jst a copy, so the operation is not being commited to the actual stored value
        //this also raises another issue
        //these objects are stored in the queue and processed later. the problem with that is the queue stores the temporary values
        //so when the action executes it doesnt update the original value

        //we cannot jst pass the original transaction obj tho bc then the program reads only withdraw for some reason. and only does withdraw for everyhtin
        transaction withDraw = new transaction(transaction.getUserName(), transaction.getUserId(), transaction.getBalance(), transaction.getRecAcc(), transaction.getTransactionId(), transaction.getAmount(), transaction.getAction());


        fundChange fundChange = new fundChange(); //Creates call to Class
        
        //TODO: QUEUE, fill the queue before executing
        userMenu.queue.add(() -> fundChange.fundChange(withDraw));

        //Add transaction to hashMap
        //userMenu.bank.computeIfAbsent(person, t -> new ArrayList<>()).add(withDraw);
        
    }

    //Method that calls deposit method
    protected void initializeDeposit(Scanner keyboard, transaction transaction){
        String person = transaction.getUserName() + transaction.getUserId();

        System.out.println("Please enter the amount you would like to Deposit: ");
        transaction.setAmount(keyboard.nextBigDecimal());

        //Iniitalize transaction Obj.
        //transaction deposit = new transaction(transaction.userName, transaction.userId, transaction.balance, transaction.recAcc, transaction.transactionId, transaction.amount, transaction.action);
        transaction deposit = new transaction(transaction.getUserName(), transaction.getUserId(), transaction.getBalance(), transaction.getRecAcc(), transaction.getTransactionId(), transaction.getAmount(), transaction.getAction());

        fundChange fundChange = new fundChange(); 

        userMenu.queue.add(() -> fundChange.fundChange(deposit));   //this action (send deposit to fundChange) is stored in the queue
                    
        //Add transaction to hashMap
        //userMenu.bank.computeIfAbsent(person, t -> new ArrayList<>()).add(deposit);
    }

    //Method that calls transfer method
    protected void initializeTransfer(Scanner keyboard, transaction transaction){
        String person = transaction.getUserName() + transaction.getUserId();

        keyboard.nextLine();

        System.out.println("Please enter the username and userId of the recieving account. Ex: Leon Kennedy1: ");
        transaction.setRecAcc(keyboard.nextLine());

        System.out.println("Please enter the amount you would like to transfer: ");
        transaction.setAmount(keyboard.nextBigDecimal());

        //Iniitalize transaction Obj.
        //transaction transfer = new transaction(transaction.userName, transaction.userId, transaction.balance, transaction.recAcc, transaction.transactionId, transaction.amount, transaction.action);
        transaction transfer = new transaction(transaction.getUserName(), transaction.getUserId(), transaction.getBalance(), transaction.getRecAcc(), transaction.getTransactionId(), transaction.getAmount(), transaction.getAction());
    
            fundChange fundChange = new fundChange(); 
        
            userMenu.queue.add(() -> fundChange.fundChange(transfer));
    
        //Add transaction to hashMap
        //userMenu.bank.computeIfAbsent(person, t -> new ArrayList<>()).add(transfer);

    }

    //Method containing home/start code
    protected void returnHome(Scanner keyboard, transaction transaction){
        System.out.println();
        System.out.println("===Welcome to the Banking Management System!===");

        System.out.println();

        System.out.println("Would you like to 1) create a new account or 2) access an existing account?");
        transaction.setInitialDecision(keyboard.nextInt());
        System.out.println();

        if(transaction.getInitialDecision() == 1){
            //Generate and assign User ID based on list #, check user.java
            createAccount(keyboard, transaction);
        }
            //choice 2: access an existing account
        else if(transaction.getInitialDecision() == 2){ //Check if they actually have an account
            //check if they have an account
            findExistingAccount(keyboard, transaction);
        }
    }

    //Method to prompt next Action
    protected void nextAction(Scanner keyboard, transaction transaction){
        System.out.println("In order to continue, please enter the number 1: ");
        transaction.setAction(keyboard.nextInt());

        System.out.println();
    }

    //Method to initialize Action
    protected void executeAction(Scanner keyboard, transaction transaction){

        if(transaction.getAction() == 1){
            //transaction.transactionId++;
            transaction.setTransactionId(transaction.getTransactionId() + 1);
            initializeWithDraw(keyboard, transaction);
        }
        else if(transaction.getAction() == 2){
            transaction.setTransactionId(transaction.getTransactionId() + 1);
            initializeDeposit(keyboard, transaction);
        }
        else if(transaction.getAction() == 3){
            transaction.setTransactionId(transaction.getTransactionId() + 1);
            initializeTransfer(keyboard, transaction);
        }
        else if(transaction.getAction() == 4){ //Questionable: if users should be able to access general summary,implementing anyways since we can always remove it
            //output general inquiry
            System.out.println();
            generalInquiry();

        }
        else if(transaction.getAction() == 6){
            returnHome(keyboard, transaction);
        }
        else if(transaction.getAction() == 5){
            endProgram(keyboard, transaction);
        }
    }

    protected void accountHistory(Scanner keyboard, transaction transaction){
        System.out.println();
        System.out.println("All actions completed! Would you like to view your account history? Enter 1) Yes 2) No");
        transaction.setSummary(keyboard.nextInt());

        if(transaction.getSummary() == 1){
            personalInquiry(transaction);
        }

        System.out.println();
    }

    protected static void endProgram(Scanner keyboard, transaction transaction){
        System.out.println("Would you like to end the program? Enter 5 to complete action: ");
        transaction.setAction(keyboard.nextInt());
        
        //transaction.exit = transaction.action;
        transaction.setExit(transaction.getAction());
    }
}