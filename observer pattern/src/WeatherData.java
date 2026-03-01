/*
    We have a WeatherData object that tracks:
    - Temperature
    - Humidity
    - Pressure

    Multiple display elements need updates whenever weather changes.

    Examples:
    - Current conditions display
    - Statistics display
    - Forecast display
    - Future unknown display types

    WeatherData  --->  Multiple Observers
    (pushes updates when state changes)
*/

import java.util.ArrayList;
import java.util.List;

public class WeatherData implements Subject {
    private List<Observer> observers;
    private float temperature;
    private float humidity;
    private float pressure;

    public WeatherData() {
        this.observers = new ArrayList<>();
    }

    @Override
    public void registerObserver(Observer o) {
        this.observers.add(o);
    }

    @Override
    public void removeObserver(Observer o) {
        this.observers.remove(o);
    }

    @Override
    public void notifyObserver() {
        for(Observer o: observers) {
            o.update(temperature, humidity, pressure);
        }
    }

    public void setMeasurements(float temperature, float humidity, float pressure) {
        this.temperature = temperature;
        this.humidity = humidity;
        this.pressure = pressure;
        measurementsChanged();
    }

    public void measurementsChanged() {
        notifyObserver();
    }
}
