package weather;

/** Wires three observers, publishes readings, then removes one subscriber. */
public class WeatherDemo {
    public static void main(String[] args) {
        WeatherStation station = new WeatherStation();
        CurrentConditionsDisplay current = new CurrentConditionsDisplay();
        StatisticsDisplay statistics = new StatisticsDisplay();
        ForecastDisplay forecast = new ForecastDisplay();
        station.addObserver(current); station.addObserver(statistics); station.addObserver(forecast);
        station.publish(24.5, 68, 1012);
        station.publish(21.0, 74, 1007);
        station.removeObserver(forecast);
        System.out.println("Forecast display removed.");
        station.publish(22.5, 70, 1016);
    }
}
