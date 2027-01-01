package pokemon;

public class FirePokemon extends Pokemon {
    private int flamePower;
    private int temperature;

    public FirePokemon(String name, int level, int flamePower, int temperature) {
        super(name, level);
        this.flamePower = flamePower;
        this.temperature = temperature;
    }

    public void flameThrower() {
        System.out.println(getName() + " throws a flame with power " + flamePower);
    }

    public void inferno() {
        System.out.println(getName() + "'s temperature is " + temperature);
    }

    @Override
    public void speaks(String msg) {
        System.out.println("**FIRE** " + getName() + " says " + msg);
    }

    public int getFlamePower() {
        return flamePower;
    }

    public void setFlamePower(int flamePower) {
        this.flamePower = flamePower;
    }

    public int getTemperature() {
        return temperature;
    }

    public void setTemperature(int temperature) {
        this.temperature = temperature;
    }

    @Override
    public String toString() {
        return "FirePokemon{" +
                "name=" + getName() +
                ", level=" + getLevel() +
                ", flamePower=" + flamePower +
                ", temperature=" + temperature +
                '}';
    }
}
