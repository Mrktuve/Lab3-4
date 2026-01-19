package persons;

import objects.Weapon;
import java.util.ArrayList;
import java.util.List;

public class Captain extends Person {
    private List<Weapon> weapons;
    
    public Captain(String name, int health) {
        super(name, health);
        this.weapons = new ArrayList<>();
    }
    
    @Override
    public void speak(String message) {
        System.out.println(">>> " + name + ": \"" + message + "\"");
    }
    
    public void acceptWeapons(List<Weapon> weapons) {
        this.weapons.addAll(weapons);
        System.out.println(name + " принимает " + weapons.size() + " оружия");
    }
    
    public List<Weapon> getWeapons() {
        return weapons;
    }
    
    public void sailAway() {
        speak("Отплываю на своем корабле!");
    }
}