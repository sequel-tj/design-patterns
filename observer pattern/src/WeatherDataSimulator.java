public class WeatherDataSimulator {
    public static void main(String[] args) {
        WeatherData wd = new WeatherData();
        CurrentConditionsDisplay cd = new CurrentConditionsDisplay(wd);
        StatisticsDisplay sd = new StatisticsDisplay(wd);
        ForecastDisplay fd = new ForecastDisplay(wd);
        wd.setMeasurements(10, 12, 2);
        wd.removeObserver(cd);
    }
}
