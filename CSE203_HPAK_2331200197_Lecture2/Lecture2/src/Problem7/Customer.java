package Problem7;

public class Customer {
    private String name;
    private String address;
    private int licenseNumber;
    public Customer(String name, String address, int licenseNumber) {
        this.name = name;
        this.address = address;
        this.licenseNumber = licenseNumber;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getAddress() {
        return address;
    }
    public void setAddress(String address) {
        this.address = address;
    }
    public int getLicenseNumber() {
        return licenseNumber;
    }
    public void setLicenseNumber(int licenseNumber) {
        this.licenseNumber = licenseNumber;
    }
    
}
