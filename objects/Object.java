package objects;

public abstract class Object {
    private String name;
    
    public Object(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }
}