package problem8;

import java.util.ArrayList;
import java.util.List;

public class Restaurant {
    private String id;
    private String name;
    private String location;
    private int rating;
    private String phoneNumber;
    private List<MenuItem> menu;

    public Restaurant() {
        menu = new ArrayList<>();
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

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public List<MenuItem> getMenu() {
        return menu;
    }

    public void setMenu(List<MenuItem> menu) {
        this.menu = menu;
    }

    public void addMenuItem(MenuItem m) {
        try {
            if (menu.contains(m)) {
                throw new IllegalArgumentException("The dish has in the menu");
            }
            menu.add(m);

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    public void removeMenuItem(MenuItem m) {
        try {
            if (!(menu.contains(m))) {
                throw new IllegalArgumentException("The dish has not in the menu");
            }
            menu.remove(m);

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

}
