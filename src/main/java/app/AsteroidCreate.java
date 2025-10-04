public class AsteroidCreate {
    public static void main(String[] args) {
        Asteroid [] asteroids = {
                new Stone(new Mars()),
                new KusokZemli(new Earth())
        };

        for(Asteroid asteroid : asteroids) {
            asteroid.boomPlanet();
        }
    }
}
