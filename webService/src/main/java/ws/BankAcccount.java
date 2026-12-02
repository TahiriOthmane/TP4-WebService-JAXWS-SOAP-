package ws;

import java.util.Date;

public class BankAcccount {
    private int account;
    private double balance;
    private Date createdAt;

    public BankAcccount() {
    }

    public BankAcccount(int account, double balance, Date createdAt) {
        this.account = account;
        this.balance = balance;
        this.createdAt = createdAt;
    }

    public int getAccount() {
        return account;
    }

    public void setAccount(int account) {
        this.account = account;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }
}
