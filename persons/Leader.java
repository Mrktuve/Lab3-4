package persons;

public class Leader extends Person {
    public Leader(String name, int health) {
        super(name, health);
    }
    
    @Override
    public void speak(String message) {
        System.out.println(">>> " + name + ": \"" + message + "\"");
    }
}