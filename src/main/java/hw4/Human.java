package hw4;

public class Human {
    private String name;
    private int stamina = 100;
    private Transport transport;
    public Human (String name, Transport transport){
        this.name = name;
        this.transport = transport;
    }

    public void sit (Transport transport){
        this.transport = transport;
        if (transport == Transport.HORSE){
            System.out.println(name + " взобрался на лошадь");
        } else if (transport == Transport.CAR) {
            System.out.println(name + " сел в машину");
        }
        else if (transport == Transport.BICYCLE) {
            System.out.println(name + " сел на велсипед");
        }
        else if (transport == Transport.VEZDEHOD) {
            System.out.println(name + " сел в вездеход");
        }
        else if (transport == null){
            System.out.println(name + " пойдет пешком");
        }
    }
    public void move(Terrain terrain){
        if (transport != null){
            System.out.println("Человек пройдет " + terrain.getDescription() + " с помощью " + transport.getDescription());
        }
        else {
            if (terrain == Terrain.FOREST) {
                System.out.println("Человек прошел лес пешком");
            } else if (terrain == Terrain.SWAMP) {
                System.out.println("Человек переходит болото пешком");
            } else if (terrain == Terrain.PLAIN) {
                System.out.println("Человек пошел по полю пешком");
            }
        }
    }
    public void info(){
        System.out.println("Имя: " + name + "\nТранспорт: " + transport.getDescription());
    }
    public void exit(){
        System.out.println(name + " вышел из " + transport.getDescription());
        transport = null;
    }
}