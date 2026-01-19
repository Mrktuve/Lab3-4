package persons;

import java.util.Random;

public class LocalGuide extends Person {
    public LocalGuide(String name, int health) {
        super(name, health);
    }
    
    @Override
    public void speak(String message) {
        System.out.println(">>> " + name + ": \"" + message + "\"");
    }
    
    public boolean guide() {
        Random random = new Random();
        if (random.nextDouble() < 0.15) {
            speak("Ой, кажется, мы заблудились...");
            return false;
        } else {
            speak("Я проведу вас к ним, пока они спят...");
            return true;
        }
    }
}