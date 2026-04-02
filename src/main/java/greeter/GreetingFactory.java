package greeter;

public class GreetingFactory {
    public static GreeterString createGreeting(String formality) {
        if ("formal".equals(formality)) {
            return new FormalGreeterString();
        } else if ("casual".equals(formality)) {
            return new CasualGreeterString();
        } else if ("intimate".equals(formality)) {
            return new IntimateGreeterString();
        } else {
            return new DefaultGreetierString();
        }
    }
}