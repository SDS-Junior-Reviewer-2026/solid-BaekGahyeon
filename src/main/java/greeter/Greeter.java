package greeter;

import static greeter.GreetingFactory.createGreeting;

public class Greeter {
    String formality ="";

    public String greet() {
        return createGreeting(this.formality).greetString();
    }

//    Factory create(string formality) ==> GreeterString만들어줌
    public void setFormality(String formality) {
        if(formality == null) this.formality = "";
        else this.formality = formality;
    }
}