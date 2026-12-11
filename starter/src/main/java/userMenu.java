import java.util.*;
import java.math.BigDecimal;

public class userMenu {

    //HashMap Creation
    protected static Map<String, ArrayList<transaction>> bank = new HashMap<>(); //(key, list)
    protected static HashMap<String, BigDecimal> balances = new HashMap<>();

    //ArrayDeque/Queue Fifo to process transactions
    protected static ArrayDeque<Runnable> queue = new ArrayDeque<>();
    
    //String person = transaction.userName + transaction.userId;
    //String would be inputted userName+assignedUserId: ex) Leon1

    public static void main(String args[]){

        Scanner keyboard = new Scanner(System.in);
        transaction transaction = new transaction();
        user user = new user();
        
        do{
            user.returnHome(keyboard, transaction);

            String person = transaction.getUserName() + transaction.getUserId();

            //Do as many actions as user wants before exiting
                while(transaction.getExit() != 5){
                    user.mainMenu(person, keyboard, transaction);
                    user.nextAction(keyboard, transaction); 
               }    

        }while(transaction.getExit() != 5);

        //String person = transaction.getUserName() + transaction.getUserId();
        //Output Queue Results
        while(!queue.isEmpty()){
            queue.pollFirst().run();
            //now that we dont have static fields, the values arent getting overwritten 
        }

        user.accountHistory(keyboard, transaction);

        System.out.println("Thank you for using our program! Have a great day!");
        System.out.println();

        //Close Scanner
        keyboard.close();
    }
}