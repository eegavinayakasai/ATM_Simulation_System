public class Account
{
    private String name;
    private int pin;
    private double balance;

    public Account(String name, int pin, double balance)
    {
        this.name = name;
        this.pin = pin;
        this.balance = balance;
    }
    public double getBalance()
    {
        return balance;
    }

    public String getName() {
        return name;
    }

    public int getPin() {
        return pin;
    }
}
