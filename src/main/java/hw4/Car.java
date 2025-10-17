package hw4;

public class Car implements Passability{
    private int fuel;
    int distance;
    public Car (int fuel){
        this.fuel = fuel;
    }
    @Override
    public void move(Terrain terrain, int distance){
        if (distance > fuel){
            System.out.println("Вам не хватит бензина. Лучше не рисковать");
        }
        if (distance < fuel) {
            if (terrain == Terrain.FOREST || terrain == Terrain.SWAMP) {
                System.out.println("Машина не может проехать через " + terrain.getDescription());
            } else {
                System.out.println("Машина проехала " + distance + "м по полю");
                fuel -= distance;
            }
        }
    }

    public void info(){
        System.out.println("Остаток бензина: " + fuel);
    }
}
