public class Stone extends Asteroid{

    protected Stone(Planet planet) {
        super(planet);
    }

    @Override
    public void boomPlanet(){
        System.out.println("Stone boom Planet");
        planet.name();
    }
}
