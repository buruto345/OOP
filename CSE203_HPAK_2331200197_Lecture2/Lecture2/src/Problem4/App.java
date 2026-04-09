package Problem4;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double interestRate = sc.nextDouble();
        long balance = sc.nextLong();
        int month = sc.nextInt();
        SavingAccount account = new SavingAccount(interestRate, balance, month);
        for (int i = 0; i < month; i++) {
            long deposit = sc.nextLong();
            account.setDeposit(deposit);
            account.totalDeposit();
            long withdraw = sc.nextLong();
            account.setWithdraw(withdraw);
            account.totalWithDraw();
            account.currentBalance();
        }
        System.out.println(account);
    }
}
