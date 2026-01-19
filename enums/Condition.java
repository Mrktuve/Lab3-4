package enums;

public enum Condition {
    HEALTHY("здоров"),
    WOUNDED("ранен"),
    DEAD("мертв");
    
    private final String description;
    
    Condition(String description) {
        this.description = description;
    }
    
    public String getDescription() {
        return description;
    }
}