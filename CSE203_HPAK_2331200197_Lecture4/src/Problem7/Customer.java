package Problem7;

import java.util.Scanner;

public class Customer extends Person {
    private String customerNumber;
    private boolean customerWish;

    public Customer(String name, String address, String phoneNumber, String customerNumber) {
        super(name, address, phoneNumber);
        this.customerNumber = customerNumber;
    }

    public String getCustomerNumber() {
        return customerNumber;
    }

    public void setCustomerNumber(String customerNumber) {
        this.customerNumber = customerNumber;
    }

    public boolean isCustomerDemand() {
        return customerWish;
    }

    public void setCustomerDemand(boolean customerDemand) {
        this.customerWish = customerDemand;
    }

    public boolean checkCustomerWish(String answer) {
        try {
            if (answer == null) {
                throw new IllegalArgumentException("The answer cannot be blank.");
            }
            if (!answer.equalsIgnoreCase("yes") && !answer.equalsIgnoreCase("no")) {
                throw new IllegalArgumentException("Answer must be Yes or No");
            }

            if (answer.equalsIgnoreCase("yes")) {
                customerWish = true;
                return true;
            } else {
                customerWish = false;
                return false;
            }

        }
        // IllegalArgumentException e là biến chứa lỗi
        catch (IllegalArgumentException e) {
            System.out.println("Error" + e.getMessage());
            // Trả về lỗi
            throw e;
        }
    }

    @Override
    public String toString() {
        if (customerWish == true) {
            return "Customer " + customerNumber + "\n Name " + getName()
                    + "\n Address " + getAddress() + "\n Phone Number " + getPhoneNumber()
                    + "\n Customer Wish to mail list: YES";
        } else if (customerWish == false) {
            return "Customer " + customerNumber + "\n Name " + getName()
                    + "\n Address " + getAddress() + "\n Phone Number " + getPhoneNumber()
                    + "\n Customer Wish to mail list: NO";
        } else {
            return null;
        }
    }

}
