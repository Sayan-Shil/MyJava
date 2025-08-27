package JavaCore.Java17.InstanceOFPattern;


class Pokemon {
    int strength;
    int speed;
    String type;
}

class LegendaryPokemon extends Pokemon{
    String LegendSkill;
}

class GodPokemon extends LegendaryPokemon{
    String doomedSkill;
}
public class typePattern {
    public static void main(String[] args) {
        GodPokemon Arceus = new GodPokemon();
        Arceus.strength = 99;
        Arceus.speed = 100;
        Arceus.type = "God";
        Arceus.LegendSkill = "Destructive Dimension";
        Arceus.doomedSkill = "Kill Universe";


        GodPokemon ChineseArceus = Arceus;


    }
}
