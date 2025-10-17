package hw4;

public class MainApp {
    public static void main(String[] args) {
        Human human = new Human("Иван", null);
        Bicycle bicycle = new Bicycle();
        Car car = new Car(40);
        Horse horse = new Horse(70);
        Vezdehod vezdehod = new Vezdehod(200);

        human.sit(Transport.CAR);
        car.info();
        car.move(Terrain.PLAIN, 20);
        car.move(Terrain.FOREST, 6);
        car.move(Terrain.SWAMP, 5);
        car.info();
        human.exit();
        System.out.println(" ");
        human.sit(Transport.BICYCLE);
        bicycle.move(Terrain.SWAMP, 10);
        bicycle.move(Terrain.PLAIN, 50);
        bicycle.move(Terrain.FOREST, 70);
        human.exit();
        System.out.println(" ");
        human.sit(Transport.HORSE);
        horse.info();
        horse.move(Terrain.SWAMP, 20);
        horse.move(Terrain.PLAIN, 40);
        horse.move(Terrain.FOREST, 12);
        horse.info();
        human.exit();
        System.out.println(" ");
        human.sit(Transport.VEZDEHOD);
        vezdehod.move(Terrain.PLAIN, 400);
        vezdehod.move(Terrain.FOREST, 150);
        vezdehod.move(Terrain.SWAMP, 20);
        vezdehod.info();
        human.exit();
        System.out.println(" ");
        human.move(Terrain.PLAIN);
        human.move(Terrain.SWAMP);
        human.move(Terrain.FOREST);
    }
}