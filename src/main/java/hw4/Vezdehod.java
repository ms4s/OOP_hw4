package hw4;

public class Vezdehod implements Passability {
    private int fuel;
    int distance;

    public Vezdehod(int fuel) {
        this.fuel = fuel;
    }

    @Override
    public void move(Terrain terrain, int distance) {
        if (distance > fuel) {
            System.out.println("Вам не хватит бензина. Лучше не рисковать");
        }
        if (distance < fuel) {
            System.out.println("Вездеход проехал " + distance + "м через " + terrain.getDescription());
            fuel -= distance;
        }
    }
        public void info () {
            System.out.println("Остаток бензина: " + fuel);
        }
    }

