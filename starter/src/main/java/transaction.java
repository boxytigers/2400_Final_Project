import java.math.BigDecimal;

public class transaction extends user{

    //Fields for User input
    //private String userName; //Their full name
    //private int userId; //User Account # By order of Acc creation
    private String recAcc;      //Recieving account name
    private int transactionId;  //Transaction # 
    private BigDecimal amount;
    private int action;           //Prompt to enter 1,2,3 for whichever associated action (witchdraw, etc.)

    //Output/Out of User Control
    private String status;
    private BigDecimal balance; //post transaction

    private transaction(String userName, int userId, BigDecimal balance, String recAcc, int transactionId, BigDecimal amount, int action){
        //TODO: 
        //  I think, by calling transaction as a subclass of user, 
        //  we might not be able to access the user fields because the fields are private. Unless we make the getters in parent class public
        super(userName, userId, balance);

        this.recAcc = recAcc;
        this.transactionId = userId + transactionId; //Questionable (might not work)
        this.amount = amount;
        this.action = action;
    }

    protected String getRecAcc(){
        return recAcc;  //recieving account
    }

    protected int getTransactionId(){
        return transactionId;
    }

    protected BigDecimal getAmount(){
        return amount;
    }

    protected int getAction(){
        return action;
    }
}
