package learn;

import org.springframework.stereotype.Service;

@Service
public class FormalGreetingService implements Greeter {

    @Override
    public String greet(String name) {
        return "Good day, " + name + ".";
    }
}