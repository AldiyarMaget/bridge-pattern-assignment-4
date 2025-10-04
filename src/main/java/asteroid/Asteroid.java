public abstract class Asteroid {
    protected Planet planet;

    protected Asteroid(Planet planet) {
        this.planet = planet;
    }

    public abstract void boomPlanet();
}
