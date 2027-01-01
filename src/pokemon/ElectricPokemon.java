package pokemon;

import pokemon.types.Electric;

public class ElectricPokemon extends Pokemon implements Electric {
    private int voltage;
    private int chargeLevel;

    public ElectricPokemon(String name, int level, int voltage, int chargeLevel) {
        super(name, level);
        this.voltage = voltage;
        this.chargeLevel = chargeLevel;
    }

    @Override
    public void thunder() {
        System.out.println(getName() + " strikes with thunder of " + voltage + " volts");
    }

    public void voltTackle() {
        System.out.println(getName() + " charges in with a volt tackle, charge level " + chargeLevel);
    }

    @Override
    public void speaks(String msg) {
        System.out.println("**ELECTRIC** " + getName() + " says " + msg);
    }

    public int getVoltage() {
        return voltage;
    }

    public void setVoltage(int voltage) {
        this.voltage = voltage;
    }

    public int getChargeLevel() {
        return chargeLevel;
    }

    public void setChargeLevel(int chargeLevel) {
        this.chargeLevel = chargeLevel;
    }

    @Override
    public String toString() {
        return "ElectricPokemon{" +
                "name=" + getName() +
                ", level=" + getLevel() +
                ", voltage=" + voltage +
                ", chargeLevel=" + chargeLevel +
                '}';
    }
}
