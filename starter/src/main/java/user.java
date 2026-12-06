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
    private String userName;
    private int userId;
    private BigDecimal balance;

    protected user(String userName, int userId, BigDecimal balance){
        this.userName = userName;
        this.userId = userId;
        this.balance = balance;
    }

    private String getUserName(){
        return userName;
    }

    private int getUserId(){
        return userId;
    }

    private BigDecimal getBalance(){
        return balance;
    }

}
