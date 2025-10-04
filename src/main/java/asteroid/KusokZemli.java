public class KusokZemli extends Asteroid{

    protected KusokZemli(Planet planet) {
        super(planet);
    }

    @Override
    public void boomPlanet(){
        System.out.println("KusokZemli boom planet");
        planet.name();
    }
}
