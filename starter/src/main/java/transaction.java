import java.math.BigDecimal;
import java.util.*;

public class transaction{

    //Fields for User input
    //private String userName; //Their full name
    //private int userId; //User Account # By order of Acc creation

    //NOTE: MAKING ALL VARIABLES PROTECTED FOR NOW, EASIER TO RUN THE CODE, FEEL FREE TO EDIT LATER :)

    protected static String userName = null;
    protected static int userId = 0;
    protected static BigDecimal balance = BigDecimal.ZERO; //0
    protected static String recAcc = null;                //Recieving account name
    protected static int transactionId = 0;                 //Transaction # 
    protected static BigDecimal amount = BigDecimal.ZERO;   //0
    protected static int action = 0;            //Prompt to enter 1,2,3 for whichever associated action (witchdraw, etc.)
    protected static int initialDecision = 0;   //Create an new account or access an existing one
    
    //Output/Out of User Control
    private String status;

    //changed from private to protected as well
    protected transaction(String userName, int userId, BigDecimal balance, String recAcc, int transactionId, BigDecimal amount, int action){
        //TODO: 
        //  I think, by calling transaction as a subclass of user, 
        //  we might not be able to access the user fields because the fields are private. Unless we make the getters in parent class public

        this.userName = userName;
        this.userId = userId++;
        this.balance = balance;
        this.recAcc = recAcc;
        this.transactionId = userId + transactionId; //Questionable (might not work)
        this.amount = amount;
        this.action = action;

    }

    protected BigDecimal getBalance(){
        return balance;
    }

    protected static String getRecAcc(){
        return recAcc;  //recieving account
    }

    protected static int getTransactionId(){
        return transactionId;
    }

    protected static BigDecimal getAmount(){
        return amount;
    }

    protected static int getAction(){
        return action;
    }

}
