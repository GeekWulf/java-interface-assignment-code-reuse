package ku.cs.assignment;

public class CreditCard implements Measurable, Comparable {
    private double balance;
    private String name;

    public CreditCard(String name, double balance) {
        this.name = name;
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }

    @Override
    public double getMeasure() {
        return balance;
    }

    @Override
    public int compareTo(Object other) {
        CreditCard o = (CreditCard) other;
        if (this.balance < o.balance) return -1;
        if (this.balance > o.balance) return 1;

        return 0;
    }

    @Override
    public String toString() {
        return name + " : " + balance;
    }
}
