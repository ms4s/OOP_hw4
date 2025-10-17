package hw4;
    public class Horse implements Passability {
        private int stamina;
        int distance;

        public Horse(int stamina) {
            this.stamina = stamina;
        }

        @Override
        public void move(Terrain terrain, int distance) {
            if (distance > stamina){
                System.out.println("Лошади не хватит выносливости. Лучше не рисковать");
            }
            if (distance < stamina) {
                if (terrain == Terrain.SWAMP) {
                    System.out.println("Лошадь не может пройти через " + terrain.getDescription());
                } else {
                    System.out.println("Лошадь прошла " + distance + "м через " + terrain.getDescription());
                    stamina -= distance;
                }
            }
        }

        public void info() {
            System.out.println("Остаток выносливости: " + stamina);
        }

    }