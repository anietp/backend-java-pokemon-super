package pokemon;

public class WaterPokemon extends Pokemon {
    private int waterPressure;
    private int swimSpeed;

    public WaterPokemon(String name, int level, int waterPressure, int swimSpeed) {
        super(name, level);
        this.waterPressure = waterPressure;
        this.swimSpeed = swimSpeed;
    }

    public void waterThrower() {
        System.out.println(getName() + " throws water with pressure " + waterPressure);
    }

    public void surf() {
        System.out.println(getName() + " surfs with speed " + swimSpeed);
    }

    @Override
    public void speaks(String msg) {
        System.out.println("**WATER** " + getName() + " says " + msg);
    }

    public int getWaterPressure() {
        return waterPressure;
    }

    public void setWaterPressure(int waterPressure) {
        this.waterPressure = waterPressure;
    }

    public int getSwimSpeed() {
        return swimSpeed;
    }

    public void setSwimSpeed(int swimSpeed) {
        this.swimSpeed = swimSpeed;
    }

    @Override
    public String toString() {
        return "WaterPokemon{" +
                "name=" + getName() +
                ", level=" + getLevel() +
                ", waterPressure=" + waterPressure +
                ", swimSpeed=" + swimSpeed +
                '}';
    }
}
