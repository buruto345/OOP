package Problem9;

public class SavingAccound extends BankAccound {
    private AccoundStatus status;

    public SavingAccound(long balance, double annualInterest) {
        super(balance, annualInterest);
        this.status = AccoundStatus.ACTIVE;
    }

    @Override
    public void deposit(long amoundDeposit) {
        if (this.status != AccoundStatus.ACTIVE) {
            super.deposit(amoundDeposit);
            if (balance > 25) {
                this.status = AccoundStatus.ACTIVE;
            }
        } else {
            super.deposit(amoundDeposit);
        }
    }

    @Override
    public void withdraw(long amoundWithdraw) {
        if (this.status == AccoundStatus.ACTIVE) {
            if (amoundWithdraw <= balance) {
                super.withdraw(amoundWithdraw);
            } else {
                System.out.println("Your accound is not enough money");
            }

        } else {
            System.out.println("Your bank accoud is inactive");
        }
    }

    @Override
    public void monthlyProcess() {
        if (noWithdraw > 4) {
            monthlyServiceCharge += (noWithdraw - 4);
            super.monthlyProcess();
        } else {
            super.monthlyProcess();
        }
    }

    @Override
    public String toString() {
        return "SavingAccound " + balance + "\n Status " + status + "\n Number Withdraw " + noWithdraw
                + "\n Monthly Service Charge " + monthlyServiceCharge;
    }

    static class InnerSavingAccound {
        public static void main(String[] args) {
            SavingAccound accound3 = new SavingAccound(1000, 0.12);
            for (int i = 0; i < 5; i++) {
                accound3.withdraw(100);
            }
            System.out.println(accound3);

        }

    }

}
