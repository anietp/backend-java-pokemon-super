import pokemon.ElectricPokemon;
import pokemon.FirePokemon;
import pokemon.GrassPokemon;
import pokemon.WaterPokemon;

public class Main {
    public static void main(String[] args) {
        FirePokemon charmander = new FirePokemon("Charmander", 10, 20, 100);
//        System.out.println(charmander);
        charmander.eats();
        charmander.speaks("Gonna get cha!");
        charmander.inferno();
        charmander.flameThrower();

        WaterPokemon squirtle = new WaterPokemon("Squirtle", 13, 15, 200);
//        System.out.println(squirtle);
        squirtle.eats();
        squirtle.speaks("Water! Water! And again... WATER!!!");
        squirtle.waterThrower();
        squirtle.surf();

        GrassPokemon bulbasaur = new GrassPokemon("Bulbasaur", 20, 20, 350);
//        System.out.println(bulbasaur);
        bulbasaur.eats();
        bulbasaur.speaks("Here! A grasprietje...");
        bulbasaur.leafStorm();
        bulbasaur.solarBeam();
        bulbasaur.thunder();

        ElectricPokemon pikachu = new ElectricPokemon("Pikachu", 40, 100, 200);
        pikachu.eats();
        pikachu.speaks("Pika, pikaaaaa!");
        pikachu.thunder();
        pikachu.voltTackle();

    }
}
