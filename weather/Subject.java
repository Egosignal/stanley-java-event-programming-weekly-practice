package weather;

/** Registration contract for objects that publish measurements. */
public interface Subject {
    void addObserver(Observer observer);
    void removeObserver(Observer observer);
    void notifyObservers();
}
