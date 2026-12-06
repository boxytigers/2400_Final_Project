import java.math.BigDecimal;

public class transaction  extends user{

    //Fields for User input
    //private String userName; //Their full name
    //private int userId; //User Account # By order of Acc creation
    private String recAcc; //Recieving account name
    private int transactionId; //Transaction # 
    private BigDecimal amount;
    private int type; //Prompt to enter 1,2,3 for whichever associated action (witchdraw, etc.)

    //Output/Out of User Control
    private String status;
    private BigDecimal balance; //post transaction

    private transaction(String userName, int userId, BigDecimal balance, String recAcc, int transactionId, BigDecimal amount, int type){
    super(userName, userId, balance);
    this.recAcc = recAcc;
    this.transactionId = userId + transactionId; //Questionable
    this.amount = amount;
    this.type = type;
    }

    private String getRecAcc(){
        return recAcc;
    }

    private int getTransactionId(){
        return transactionId;
    }

    private BigDecimal getAmount(){
        return amount;
    }

    private int getType(){
        return type;
    }
}
