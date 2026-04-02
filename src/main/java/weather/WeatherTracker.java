package weather;
import weather.WeatherFactory;

import static weather.WeatherFactory.weatherAlert;

public class WeatherTracker {
    String currentConditions;
    Phone phone;
    Email email;

    public WeatherTracker() {
        phone = new Phone();
        email = new Email();
    }

    public void setCurrentConditions(String weatherDescription) {
        this.currentConditions = weatherDescription;

        System.out.print(weatherAlert(weatherDescription).generateWeatherAlert(weatherDescription));

    }


}