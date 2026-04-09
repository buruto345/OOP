package problem8;

public class MenuItem {
    private String id;
    private String name;
    private long price;
    private String decription;
    private int unitOnHand;

    
    public MenuItem(String id, String name, long price, String decription, int unitOnHand) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.decription = decription;
        this.unitOnHand = unitOnHand;
    }

    public int getUnitOnHand() {
        return unitOnHand;
    }

    public void setUnitOnHand(int unitOnHand) {
        this.unitOnHand = unitOnHand;
    }

    

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public long getPrice() {
        return price;
    }

    public void setPrice(long price) {
        this.price = price;
    }

    public String getDecription() {
        return decription;
    }

    public void setDecription(String decription) {
        this.decription = decription;
    }

}
