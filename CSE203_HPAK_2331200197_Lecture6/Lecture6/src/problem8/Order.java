package problem8;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

import javax.imageio.IIOException;

public class Order {
    private String id;
    private LocalDate oderDate;
    private Customer c;
    private Map<MenuItem, Integer> items;

    public Order() {
        items = new HashMap<>();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public LocalDate getOderDate() {
        return oderDate;
    }

    public void setOderDate(LocalDate oderDate) {
        this.oderDate = oderDate;
    }

    public Customer getC() {
        return c;
    }

    public void setC(Customer c) {
        this.c = c;
    }

    public Map<MenuItem, Integer> getItems() {
        return items;
    }

    public void setItems(Map<MenuItem, Integer> items) {
        this.items = items;
    }

    public void addMenuItem(MenuItem m, int amountProduct) {
        try {
            if (m.getUnitOnHand() - amountProduct < 0) {
                throw new IllegalArgumentException("There is not enough for order");
            }
            if (items.containsKey(m)) {
                items.put(m, items.get(m) + amountProduct);
            } else {
                items.put(m, amountProduct);
            }
            m.setUnitOnHand(m.getUnitOnHand() - amountProduct);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

    }

    public void removeMenuItem(MenuItem m) {
        if (items.get(m) > 1) {
            items.put(m, items.get(m) - 1);
        } else {
            items.remove(m);
        }
        m.setUnitOnHand(m.getUnitOnHand() + 1);
    }

    public long getSubTotal() {
        long subtotal = 0;
        for (Map.Entry<MenuItem, Integer> entry : items.entrySet()) {
            subtotal += entry.getKey().getPrice() * entry.getValue();
        }
        return subtotal;
    }
}
