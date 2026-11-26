package weather;

/** Tracks the lowest and highest temperatures received so far. */
public class StatisticsDisplay implements Observer {
    private double minimum = Double.POSITIVE_INFINITY;
    private double maximum = Double.NEGATIVE_INFINITY;
    public void update(double temperature, double humidity, double pressure) {
        minimum = Math.min(minimum, temperature);
        maximum = Math.max(maximum, temperature);
        System.out.printf("Temperature range: %.1f C to %.1f C%n", minimum, maximum);
    }
}
