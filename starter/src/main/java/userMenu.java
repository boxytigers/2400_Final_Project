import java.util.*;

public class userMenu {

    //HashMap Creation
    protected static Map<String, List<transaction>> bank = new HashMap<>(); //(key, list)

    //ArrayDeque/Queue Fifo to process transactions
    protected static ArrayDeque<transaction> queue = new ArrayDeque<>();
    
    //String person = transaction.userName + transaction.userId;
    //String would be inputted userName+assignedUserId: ex) Leon1

    public static void main(String args[]){

        Scanner keyboard = new Scanner(System.in);
        
        do{
            user.returnHome(keyboard);

            String person = transaction.userName + transaction.userId;

            //Do as many actions as user wants before exiting
            user.mainMenu(person, keyboard);
            user.nextAction(keyboard);

        }while(transaction.action != 5);

        //Output Queue Results
        
        //Close Scanner
        keyboard.close();
    }
}