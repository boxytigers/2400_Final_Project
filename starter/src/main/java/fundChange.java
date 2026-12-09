import java.math.BigDecimal;
import java.util.ArrayList;
//private classes and methods cannot be called from other classes
//can create a public method which runs public methods, while keeping sensitive methods private
//private: can only access within current class
//public: literally everyone can use it
//protected: can be used throughout project, but is closed to 'World' (world meaning even in different packages)
import java.util.List;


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
            String person = transaction.userName + transaction.userId;
            withdraw();
            userMenu.bank.computeIfAbsent(person, t -> new ArrayList<>()).add(transaction);
            //return balance;
        }
        else if (action == 2)    //deposit
        {
            String person = transaction.userName + transaction.userId;
            deposit();
            userMenu.bank.computeIfAbsent(person, t -> new ArrayList<>()).add(transaction);
            //return balance;
        }
        else if (action == 3)    //transfer
        {
            String person = transaction.userName + transaction.userId;
            transfer();
            userMenu.bank.computeIfAbsent(person, t -> new ArrayList<>()).add(transaction);
            //return balance;
        }

        return balance;     //return a updated version of balance after transaction happens
    }

    private BigDecimal withdraw()
    {
        //compareTo: -1 = less that, 0 = equal, 1 = grater than
        if(amount.compareTo(balance) <= 0) //"is amount less than or equal to balance"
        {
            transaction.balance = balance.subtract(amount);

            System.out.println();
            System.out.println("Your withdrawal was successful!");
            System.out.println("This is your new balance: $" + balance);
            
        }
        else
        {
            System.out.println("Insufficient funds for requested withdraw");
        }
        return balance;
    }

    private void deposit()
    {
        transaction.balance = balance.add(amount);
        System.out.println();
        System.out.println("Your deposit was successful!");
        System.out.println("Your new balance is: $" + balance);
    }

    private void transfer()
    {
        //TODO 
        //subtract from user, add to target
        //check if htey have enough money to transfer
        //check if recipient exists 
        if (!userMenu.bank.containsKey(recAcc)){
            System.out.println("User does not exist!");
            return;
        }
        
        if(amount.compareTo(balance) <= 0) //"is amount less than or equal to balance"
        {
            //balance = balance.subtract(amount); 
            withdraw(); //subtract from the current user

            //add to the rec Acc
            List<transaction> targetTransaction = userMenu.bank.get(recAcc);

            transaction target = targetTransaction.get(targetTransaction.size() - 1);
            target.setBalance(target.getBalance().add(amount));
            //userMenu.bank.get(balance);
        }
        else
        {
            System.out.println("Insufficient funds for the requested transfer");
        }
    }
}
