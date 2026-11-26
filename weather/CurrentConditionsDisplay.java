package weather;

/** Displays the most recent temperature and humidity. */
public class CurrentConditionsDisplay implements Observer {
    public void update(double temperature, double humidity, double pressure) {
        System.out.printf("Current: %.1f C, humidity %.0f%%%n", temperature, humidity);
    }
}
