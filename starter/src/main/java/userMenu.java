import java.util.*;

public class userMenu {

    //HashMap Creation
    protected static Map<String, ArrayList<transaction>> bank = new HashMap<>(); //(key, list)

    //ArrayDeque/Queue Fifo to process transactions
    protected static ArrayDeque<Runnable> queue = new ArrayDeque<>();
    
    //String person = transaction.userName + transaction.userId;
    //String would be inputted userName+assignedUserId: ex) Leon1

    public static void main(String args[]){

        Scanner keyboard = new Scanner(System.in);
        
        do{
            user.returnHome(keyboard);

            String person = transaction.userName + transaction.userId;

            //Do as many actions as user wants before exiting
                while(transaction.exit != 5){
                    user.mainMenu(person, keyboard);
                    user.nextAction(keyboard); 
               }    

        }while(transaction.exit != 5);

        //Output Queue Results
        while(!queue.isEmpty()){
            queue.pollFirst().run();
        }

        user.accountHistory(keyboard);

        System.out.println("Thank you for using our program! Have a great day!");
        System.out.println();

        //Close Scanner
        keyboard.close();
    }
}