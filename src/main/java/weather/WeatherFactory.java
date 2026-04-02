package weather;

public class WeatherFactory {
    public static Notifier weatherAlert(String weatherDescription) {
        if (weatherDescription == "rainy") {
            return new Phone();

        }
        else{return new Email();}

    }
}
