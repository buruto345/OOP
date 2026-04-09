package problem5;

import java.util.ArrayList;
import java.util.List;

public class NewAgency implements Subject {
    private List<Observer> observers;

    public NewAgency() {
        observers = new ArrayList<>();
    }

    @Override
    public void addObserver(Observer observer) {
        observers.add(observer);

    }

    @Override
    public void notifyObserver(String messenge) {
        for (Observer observer : observers) {
            System.out.println(observer.update(messenge));
        }
    }

    @Override
    public void removeObserver(Observer observer) {
        observers.remove(observer);

    }

}
