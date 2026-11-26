package weather;

/** Receives one complete weather measurement. */
public interface Observer {
    void update(double temperature, double humidity, double pressure);
}
