package persons;

import java.util.Random;

public class Villain extends Person {
    private boolean isMain;
    private boolean escaped;
    
    public Villain(String name, int health, boolean isMain) {
        super(name, health);
        this.isMain = isMain;
        this.escaped = false;
    }
    
    @Override
    public void speak(String message) {
        System.out.println(">>> " + name + ": \"" + message + "\"");
    }
    
    public boolean tryToEscape() {
        if (!isAlive()) return false;
        
        Random random = new Random();
        escaped = random.nextBoolean();
        if (escaped) {
            speak("Убегаю на корабль! Вернусь с подкреплением!");
        }
        return escaped;
    }
    
    public boolean isMain() { 
        return isMain; 
    }
    
    public boolean hasEscaped() { 
        return escaped; 
    }
}