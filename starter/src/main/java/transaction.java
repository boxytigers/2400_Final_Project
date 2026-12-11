import java.math.BigDecimal;
import java.util.*;

public class transaction{

    //cannot have static fields because each instance of object will overwrite the previous value
    //when making calls to the fields, we will need to instantiate the class first
    private String userName = null;
    private int userId = 0;
    private BigDecimal balance = BigDecimal.ZERO; //0
    private String recAcc = null;                //Recieving account name
    private BigDecimal amount = BigDecimal.ZERO;   //0
    private int action = 0;            //Prompt to enter 1,2,3 for whichever associated action (witchdraw, etc.)
    private int initialDecision = 0;   //Create an new account or access an existing one
    private int exit = 0;
    private int transactionId = 0;
    private int summary = 0;

    
    //Output/Out of User Control
    private String status;

    transaction(){
        userName = "";
        userId++;
        balance = BigDecimal.ZERO;
        recAcc = "";
        transactionId = 0;
        amount = BigDecimal.ZERO;
        action = 0;
    }

    //temporary public so user.java can read it during acc creation
    public transaction(String userName, int userId, BigDecimal balance, String recAcc, int transactionId, BigDecimal amount, int action){

        this.userName = userName;
        this.userId = userId++;
        this.balance = balance;
        this.recAcc = recAcc;
        this.transactionId = transactionId;
        this.amount = amount;
        this.action = action;
    }

    //Setters
    public void setUserName(String userName){
        this.userName = userName;
    }

    public void setUserId(int userId){
        this.userId = userId;
    }

    public void setBalance(BigDecimal balance){
        this.balance = balance;
    }

    public void setTransactionId(int transactionId){
        this.transactionId = transactionId;
    }

    public void setRecAcc(String recAcc){
        this.recAcc = recAcc;  //recieving account
    }

    public void setAmount(BigDecimal amount){
        this.amount = amount;
    }

    public void setAction(int action){
        this.action = action;
    }

    public void setInitialDecision(int initialDecision)
    {
        this.initialDecision = initialDecision;
    }

    public void setSummary(int summary)
    {
        this.summary = summary;
    }
    public void setExit(int exit)
    {
        this.exit = exit;
    }


    //Getters
    protected String getUserName(){
        return userName;
    }

    protected int getUserId(){
        return userId;
    }

    protected BigDecimal getBalance(){
        return balance;
    }

    protected int getTransactionId(){
        return transactionId;
    }

    protected String getRecAcc(){
        return recAcc;  //recieving account
    }

    protected BigDecimal getAmount(){
        return amount;
    }

    protected int getAction(){
        return action;
    }

    protected int getInitialDecision(){
        return initialDecision;
    }

    protected int getSummary(){
        return summary;
    }
    protected int getExit(){
        return exit;
    }
}
