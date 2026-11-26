package weather;

/** Gives a simple forecast based on pressure movement. */
public class ForecastDisplay implements Observer {
    private Double previousPressure;
    public void update(double temperature, double humidity, double pressure) {
        String forecast = previousPressure == null ? "Collecting trend" : pressure > previousPressure ? "Pressure rising" : pressure < previousPressure ? "Pressure falling" : "Pressure steady";
        System.out.println("Forecast: " + forecast);
        previousPressure = pressure;
    }
}
