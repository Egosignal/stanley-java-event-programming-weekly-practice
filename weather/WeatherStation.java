package weather;

import java.util.ArrayList;
import java.util.List;

/** Stores the newest measurement and notifies a snapshot of registered observers. */
public class WeatherStation implements Subject {
    private final List<Observer> observers = new ArrayList<>();
    private double temperature, humidity, pressure;

    public void addObserver(Observer observer) {
        if (observer == null) throw new IllegalArgumentException("Observer is required");
        if (!observers.contains(observer)) observers.add(observer);
    }
    public void removeObserver(Observer observer) { observers.remove(observer); }
    public void notifyObservers() {
        for (Observer observer : new ArrayList<>(observers)) observer.update(temperature, humidity, pressure);
    }
    public void publish(double temperature, double humidity, double pressure) {
        if (humidity < 0 || humidity > 100) throw new IllegalArgumentException("Humidity must be 0 to 100");
        this.temperature = temperature; this.humidity = humidity; this.pressure = pressure;
        notifyObservers();
    }
}
