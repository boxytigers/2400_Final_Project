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
        String person = transaction.getUserName() + transaction.getUserId();

        balance = userMenu.balances.get(person); //get current account balance

        action = transaction.getAction();   //Questionable. action is of type 'int' not BigDecimal
        amount = transaction.getAmount();
        recAcc = transaction.getRecAcc();   //Questionable
        
     
        if (action == 1)    //withdraw
        {
            withdraw(transaction);

            userMenu.balances.put(person,balance);    //save the updated balance
            transaction.setBalance(balance);    //update the balance within the transaction after withdraw operation is done on it
           
        }
        else if (action == 2)    //deposit
        {
            deposit(transaction);
            transaction.setBalance(balance); 
           
        }
        else if (action == 3)    //transfer
        {
            transfer(transaction);
            transaction.setBalance(balance);
            //userMenu.bank.computeIfAbsent(person, t -> new ArrayList<>()).add(transaction);
        }
        return balance;     //return a updated version of balance after transaction happens
    }

    private void withdraw(transaction transaction)
    {
        //compareTo: -1 = less that, 0 = equal, 1 = grater than
        if(amount.compareTo(balance) <= 0) //"is amount less than or equal to balance"
        {
            String person = transaction.getUserName() + transaction.getUserId();
            balance = balance.subtract(amount);

            System.out.println();
            System.out.println("Your withdrawal was successful!");
            System.out.println("This is your new balance: $" + balance);

            userMenu.bank.computeIfAbsent(person, t -> new ArrayList<>()).add(transaction);
        }
        else
        {
            System.out.println("Insufficient funds for requested withdraw");
        }
        //return balance;
    }

    private void deposit(transaction transaction)
    {
        String person = transaction.getUserName() + transaction.getUserId();

        balance = balance.add(amount);
        System.out.println();
        System.out.println("Your deposit was successful!");
        System.out.println("Your new balance is: $" + balance);

        userMenu.bank.computeIfAbsent(person, t -> new ArrayList<>()).add(transaction);
    }

    private void transfer(transaction transaction)
    {
        String person = transaction.getUserName() + transaction.getUserId();
        //TODO 
        //subtract from user, add to target
        //check if htey have enough money to transfer
        //check if recipient exists 
        if(!userMenu.bank.containsKey(recAcc) || recAcc.equals(person)){
            System.out.println("Invalid User!");
        }
        else if(amount.compareTo(balance) <= 0) //"is amount less than or equal to balance"
        {
            balance = balance.subtract(amount); 
            //withdraw(transaction); //subtract from the current user

            //add amount to the recipient's account
            List<transaction> targetTransaction = userMenu.bank.get(recAcc);

            transaction target = targetTransaction.get(targetTransaction.size() - 1);
            target.setBalance(target.getBalance().add(amount));
            //userMenu.bank.get(balance);
            userMenu.bank.computeIfAbsent(person, t -> new ArrayList<>()).add(transaction);
            System.out.println("Your transfer was a SUCCESS");
        }
        else if(amount.compareTo(balance) == -1)
        {
            System.out.println("Insufficient funds for the requested transfer");
        }
    }
}