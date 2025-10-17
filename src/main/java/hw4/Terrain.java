package hw4;

public enum Terrain {
    FOREST("Лес"),
    PLAIN("Поле"),
    SWAMP("Болото");
    private String description;

    Terrain(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
