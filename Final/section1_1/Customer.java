package section1_1;

public class Customer {

    private String ID;
    private String name;
    private String phoneNumber;

    public Customer(String ID, String name, String phoneNumber) {
        this.ID = ID;
        this.name = name;
        this.phoneNumber = phoneNumber;
    }

    public String getID()          { return ID; }
    public String getName()        { return name; }
    public String getPhoneNumber() { return phoneNumber; }

    public void setID(String ID)               { this.ID = ID; }
    public void setName(String name)           { this.name = name; }
    public void setPhoneNumber(String phone)   { this.phoneNumber = phone; }


    @Override
    public String toString() {
        return name + " (" + ID + ")";
    }
}
