import java.util.HashMap;

public class Bank
{
    private HashMap<Integer, Account> accounts = new HashMap<>();

    public void addAccount(Account account)
    {
        accounts.put(account.getPin(), account);
    }
    public Account getAccount(int pin)
    {
        return accounts.get(pin);
    }
}
