public class ForecastDisplay implements Observer {

    private float lastPressure;
    private float currentPressure = 29.92f;
    private Subject weatherData;

    public ForecastDisplay(Subject weatherData) {
        this.weatherData = weatherData;
        weatherData.registerObserver(this);
    }

    public void stop() {
        weatherData.removeObserver(this);
    }
    @Override
    public void update(float temp, float humidity, float pressure) {
        lastPressure = currentPressure;
        currentPressure = pressure;
        display();
    }

    public void display() {
        if (currentPressure > lastPressure) {
            System.out.println("Improving weather ahead!");
        } else if (currentPressure == lastPressure) {
            System.out.println("More of the same");
        } else {
            System.out.println("Watch out for cooler, rainy weather");
        }
    }
}
