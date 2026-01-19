package objects;
import enums.*;
import exceptions.*;

public class Weapon extends Object {
    private WeaponType type;
    private int magazine;
    
    public Weapon(String name, WeaponType type, int magazine) {
        super(name);
        this.type = type;
        this.magazine = magazine;
    }
    
    public void fire() throws NoAmmunitionException {
        if (magazine > 0) {
            magazine--;
            System.out.println("Произведен выстрел из " + getName());
        } else {
            throw new NoAmmunitionException("Магазин пуст! Невозможно произвести выстрел.");
        }
    }

    public WeaponType getType() {
        return type;
    }
}