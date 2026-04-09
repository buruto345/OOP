package TestProblem4;

public class SavingAccount {
    private double interestRate;
    private long balance;
    private long withdraw;
    private long deposit;
    private int month;
    private double monthlyInterest;
    private double totalInterest;
    private long totalDeposit;
    private long totalWithDraw;
    private Status status;

    public SavingAccount(double interestRate, long balance, int month) {
        this.interestRate = interestRate / 12.0;
        this.balance = balance;
        this.withdraw = 0;
        this.deposit = 0;
        this.month = month;
        this.monthlyInterest = this.balance * this.interestRate;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public long getBalance() {
        return balance;
    }

    public void setBalance(long balance) {
        this.balance = balance;
    }

    public long getWithdraw() {
        return withdraw;
    }

    public void setWithdraw(long withdraw) {
        this.status = Status.WITHDRAW;
        this.withdraw = withdraw;
    }

    public long getDeposit() {
        return deposit;
    }

    public void setDeposit(long deposit) {
        this.status = Status.DEPOSIT;
        this.deposit = deposit;
    }

    public int getMonth() {
        return month;
    }

    public void setMonth(int month) {
        this.month = month;
    }

    public double totalMonthlyInterest() {
        for (int i = 0; i < this.month; i++) {
            this.totalInterest += this.monthlyInterest;
        }
        return Math.round(this.totalInterest);
    }

    public long totalDeposit() {
        return this.totalDeposit += this.deposit;
    }

    public long totalWithDraw() {
        return this.totalWithDraw += this.withdraw;
    }
    public long addingMonthlyInterest () {
        return this.balance += this.monthlyInterest;
    }

    public void updateBalance() {
        if (this.status == Status.DEPOSIT) {
            this.balance += this.deposit;
        } else if (this.status == Status.WITHDRAW) {
            this.balance -= this.withdraw;
        }
    }

    @Override
    public String toString() {
        return "SavingAccount balance: " + balance + " totalInterest " + totalMonthlyInterest() + " totalDeposit "
                + totalDeposit + " totalWithDraw " + totalWithDraw;
    }

}
