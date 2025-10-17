package hw4;

public class Bicycle implements Passability {
    int distance;
    public Bicycle(){
    }
    @Override
    public void move(Terrain terrain, int distance){
        if (terrain == Terrain.SWAMP){
            System.out.println("Велосипед не может проехать через " + terrain.getDescription());
        }
        else{
            System.out.println("Велосипед проехал " + distance + "м через "  + terrain.getDescription());
        }
    }
}
