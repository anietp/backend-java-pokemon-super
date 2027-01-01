package pokemon;

import pokemon.types.Electric;

public class GrassPokemon extends Pokemon implements Electric {
    private int leafCount;
    private int growthSpeed;

    public GrassPokemon(String name, int level, int leafCount, int growthSpeed) {
        super(name, level);
        this.leafCount = leafCount;
        this.growthSpeed = growthSpeed;
    }

    public void leafStorm() {
        System.out.println(getName() + " unleashes a storm of " + leafCount + " leaves");
    }

    public void solarBeam() {
        System.out.println(getName() + " fires a solar beam, growth speed " + growthSpeed);
    }

    @Override
    public void speaks(String msg) {
        System.out.println("**GRASS** " + getName() + " says " + msg);
    }

    public int getLeafCount() {
        return leafCount;
    }

    public void setLeafCount(int leafCount) {
        this.leafCount = leafCount;
    }

    public int getGrowthSpeed() {
        return growthSpeed;
    }

    public void setGrowthSpeed(int growthSpeed) {
        this.growthSpeed = growthSpeed;
    }

    @Override
    public String toString() {
        return "GrassPokemon{" +
                "name=" + getName() +
                ", level=" + getLevel() +
                ", leafCount=" + leafCount +
                ", growthSpeed=" + growthSpeed +
                '}';
    }

    @Override
    public void thunder() {
        System.out.println(getName() + " strikes with thunder");
    }
}
