package enums;

public enum WeaponType {
    GUN("ружье"),
    SABER("сабля"),
    CROSSBOW("арбалет"),
    BOW("лук");
    
    private final String name;
    
    WeaponType(String name) {
        this.name = name;
    }
    
    public String getName() {
        return name;
    }
}