package Problem9;

public class BankAccound {
    protected long balance;
    private int noDeposit;
    protected int noWithdraw;
    private double annualInterest;
    protected long monthlyServiceCharge;

    public BankAccound(long balance, double annualInterest) {
        this.balance = balance;
        this.annualInterest = annualInterest;
    }

    public long getBalance() {
        return balance;
    }

    public int getNoDeposit() {
        return noDeposit;
    }

    public int getNoWithdraw() {
        return noWithdraw;
    }

    public double getAnnualInterest() {
        return annualInterest;
    }

    public long getMonthlyServiceCharge() {
        return monthlyServiceCharge;
    }

    public void deposit(long amoundDeposit) {
        this.balance += amoundDeposit;
        this.noDeposit++;
    }

    public void withdraw(long amountWithdraw) {
        this.balance -= amountWithdraw;
        this.noWithdraw++;
    }

    public void calcInterest() {
        this.balance = (long) (this.balance + this.balance * (this.annualInterest / 12.0));
    }

    public void monthlyProcess() {
        this.balance -= this.monthlyServiceCharge;
        calcInterest();
        this.noDeposit = 0;
        this.noWithdraw = 0;
        this.monthlyServiceCharge = 0;
    }

    public void setMonthlyServiceCharge(long monthlyServiceCharge) {
        this.monthlyServiceCharge = monthlyServiceCharge;
    }

}
