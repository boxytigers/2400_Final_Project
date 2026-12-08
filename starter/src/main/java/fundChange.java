import java.math.BigDecimal;    
//private classes and methods cannot be called from other classes
//can create a public method which runs public methods, while keeping sensitive methods private
//private: can only access within current class
//public: literally everyone can use it
//protected: can be used throughout project, but is closed to 'World' (world meaning even in different packages)


//check for if the amount is negative, if the account is missing, if you're trying to self transfer, if theres a duplicate ID in another class
//the only exception this class handles is 'insufficient funds'
public class fundChange {
    int action;             //what method do we run
    BigDecimal balance;    
    BigDecimal amount;     //what is the amount being processed

    String recAcc;     //what is the recieving account for a transfer?

    public BigDecimal fundChange(transaction transaction)
    {
        action = transaction.getAction();   //Questionable. action is of type 'int' not BigDecimal
        balance = transaction.getBalance();
        amount = transaction.getAmount();

        //this may not work, or must be specifically initialized when called bc we are using a bigdecimal return type and recAcc is a string...
        recAcc = transaction.getRecAcc();   //Questionable
     
        if (action == 1)    //withdraw
        {
            withdraw();
        }
        else if (action == 2)    //deposit
        {
            deposit();
        }
        else if (action == 3)    //transfer
        {
            transfer();
        }

        return balance;     //return a updated version of balance after transaction happens
    }

    private void withdraw()
    {
        //compareTo: -1 = less that, 0 = equal, 1 = grater than
        if(amount.compareTo(balance) <= 0) //"is amount less than or equal to balance"
        {
            balance = balance.subtract(amount);
        }
        else
        {
            System.out.println("Insufficient funds for requested withdraw");
        }
    }

    private void deposit()
    {
        balance = balance.add(amount);
    }

    private void transfer()
    {
        //TODO 
        //subtract from user, add to target
        withdraw();

        //target is transaction object which deposits the amount in their acount
        //transaction target = new transaction("username", 1,1, "recAcc", 1, amount, 2);
        bank transaction = transaction.get(recAcc);
        transaction.setBalance(recAcc.getBalance() + amount);
    }
}
