package persons;

import enums.Condition;
import java.util.Objects;

public abstract class Person {
    protected String name;
    protected Condition condition;
    protected int health;
    
    public Person(String name, int health) {
        this.name = name;
        this.health = health;
        this.condition = health > 0 ? Condition.HEALTHY : Condition.DEAD;
    }
    
    public abstract void speak(String message);
    
    public void takeDamage(int damage) {
        if (condition == Condition.DEAD) return;
        
        health -= damage;
        if (health <= 0) {
            health = 0;
            condition = Condition.DEAD;
        } else if (health < 30) {
            condition = Condition.WOUNDED;
        }
    }
    
    public boolean isAlive() {
        return condition != Condition.DEAD;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Person person = (Person) o;
        return health == person.health && 
               Objects.equals(name, person.name) && 
               condition == person.condition;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(name, condition, health);
    }
    
    @Override
    public String toString() {
        return name + " [" + condition + ", здоровье=" + health + "]";
    }
    
    // Геттер для здоровья
    public int getHealth() { 
        return health; 
    }
    
    public String getName() { 
        return name; 
    }
    
    public void setHealth(int health) { 
        this.health = health; 
        if (health <= 0) {
            condition = Condition.DEAD;
        }
    }
}