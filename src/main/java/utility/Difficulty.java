package utility;

public enum Difficulty {

    EASY("Easy"),

    MEDIUM("Medium"),

    HARD("Hard");
    
    private final String name;

    private Difficulty(final String name) {
        this.name = name;
    }

    public String toString() {
        return this.name;
    }
}
