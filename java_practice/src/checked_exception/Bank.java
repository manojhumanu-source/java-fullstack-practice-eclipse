package checked_exception;



class BalanceException extends Exception
{
    String balance;

    BalanceException(String balance)
    {
        this.balance = balance;
    }

    public String getMessage()
    {
        return balance;
    }
}

public class Bank
{
    static void withdraw() throws BalanceException
    {
        int balance = 5000;
        int amount = 7000;

        if(amount <= balance)
        {
            System.out.println("Withdrawal successful");
        }
        else
        {
            throw new BalanceException("Insufficient balance");
        }
    }

    public static void main(String[] args)
    {
        try
        {
            withdraw();
        }
        catch(BalanceException e)
        {
            System.out.println(e.getMessage());
        }
    }
}


