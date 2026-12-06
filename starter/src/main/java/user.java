import java.math.BigDecimal;

public class user {

    /*
        - Name
        - ID from transaction = UserId + Transaction#
        - Current Balance
        - Order of ACC creation
        - Transaction ID starts with counter of ACC creation
        Ex: 3rd to make an account, ID# 3

        Write a method to sync transaction and balance

    */

    //NOTE: MAKING ALL VARIABLES PROTECTED FOR NOW, EASIER TO RUN THE CODE, FEEL FREE TO EDIT LATER :)
    
    protected static String userName = "null";
    protected static int userId = 0;
    protected static BigDecimal balance = BigDecimal.ZERO; //0

    protected user(String userName, int userId, BigDecimal balance){
        this.userName = userName;
        this.userId = userId++; //TODO: Don't set == to userID, set equal to list # or userID counter
        this.balance = balance;
    }

    protected static String getUserName(){
        return userName;
    }

    protected static int getUserId(){
        return userId;
    }

    protected static BigDecimal getBalance(){
        return balance;
    }

}
