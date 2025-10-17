package hw4;

public enum Transport {
    HORSE("Лошадь"),
    VEZDEHOD("Вездеход"),
    CAR("Машина"),
    BICYCLE("Велосипед");
    private String description;

    Transport(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
