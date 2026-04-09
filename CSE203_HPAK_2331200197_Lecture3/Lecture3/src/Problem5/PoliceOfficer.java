package Problem5;

public class PoliceOfficer {

    private String name;
    private String badgeNumber;

    public PoliceOfficer(String name, String badgeNumber) {
        this.name = name;
        this.badgeNumber = badgeNumber;
    }

    public String getName() {
        return name;
    }

    public String getBadgeNumber() {
        return badgeNumber;
    }
    @Override
    public String toString() {
        return "Name: " + name + " Badge Number: " + badgeNumber;
    }
}