package exceptions;

public class NoAmmunitionException extends Exception {
    public NoAmmunitionException(String message) {
        super(message);
    }
    
    @Override
    public String getMessage() {
        return "Проблема с оружием: " + super.getMessage();
    }
}