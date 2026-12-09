package notification;

import java.util.ArrayList;
import java.util.List;

public class OrderNotifier {
    private List<OrderObserver> observers = new ArrayList<>();

    public OrderNotifier() {
    }

    public void addObserver(OrderObserver observer) {
        if (observer == null) {
            System.out.println("Error: observer cannot be empty.");
        } else {
            observers.add(observer);
        }
    }

    public void removeObserver(OrderObserver observer) {
        observers.remove(observer);
    }

    public void notifyObservers(String message) {
        for (OrderObserver observer : observers) {
            observer.update(message);
        }
    }

    public int getObserverCount() {
        return observers.size();
    }
}
