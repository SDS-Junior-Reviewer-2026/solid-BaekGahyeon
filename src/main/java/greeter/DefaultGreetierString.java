package greeter;

public class DefaultGreetierString implements GreeterString {
    @Override
    public String greetString() {
        return "Hello.";
    }
}
