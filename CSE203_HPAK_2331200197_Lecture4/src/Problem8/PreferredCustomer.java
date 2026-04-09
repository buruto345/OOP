package Problem8;

import Problem7.*;

public class PreferredCustomer extends Customer {
    private int amountSpend;
    private double discound;

    public PreferredCustomer(String name, String address, String phoneNumber, String customerNumber, int amountSpend) {
        super(name, address, phoneNumber, customerNumber);
        this.amountSpend = amountSpend;
        this.discound = 0;
    }

    public int getAmountSpend() {
        return amountSpend;
    }

    public void setAmountSpend(int amountSpend) {
        this.amountSpend = amountSpend;
    }

    public double getDiscound() {
        double discoundLevel[] = { 0, 0.05, 0.06, 0.07, 0.1 };
        int amountSpendLevel[] = { 0, 500, 1000, 1500, 2000, Integer.MAX_VALUE / 2 };
        for (int i = 1; i < discoundLevel.length; i++) {
            if (this.amountSpend <= amountSpendLevel[i]) {
                discound = discoundLevel[i];
                break;
            }
        }
        return discound;
    }

    @Override
    public String toString() {
        return "PreferredCustomer " + amountSpend + "\n discound " + discound
                + "\n Name " + getName()
                + "\n Customer Number " + getCustomerNumber()
                + "\n Address " + getAddress()
                + "\n Phone Number " + getPhoneNumber();
    }

}
