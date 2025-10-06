import java.util.ArrayList;
import java.util.Arrays;

public class HorrorMain
{

    public static void main(String[] args)
    {
        HorrorCharacter horrorCharacter = null;
        Vampire vampire = new Vampire("Dracula", 100, Vulnerabilty.values());
        Werewolf werewolf = new Werewolf("Man Wolf", 150, Vulnerabilty.values());
        Zombie zombie = new Zombie("Steve", 120, Vulnerabilty.values());

        /**
         * Demonstrates the functionality of each monster
         * through polymorphism
         */



        horrorCharacter = vampire;
        horrorCharacter.attack();
        vampire.transform();
        horrorCharacter.attack();
        horrorCharacter.flee();

        System.out.println(" ");

        horrorCharacter = werewolf;
        horrorCharacter.attack();
        werewolf.transform();
        horrorCharacter.attack();
        horrorCharacter.flee();

        System.out.println(" ");

        horrorCharacter = zombie;
        horrorCharacter.attack();
        horrorCharacter.flee();

        System.out.println(" ");

        /**
         * Displays the vulnerabilities of each monster
         * doesn't work properly yet
         */

        System.out.println("Vampire Vulnerabilities:");
        for(Vulnerabilty v : horrorCharacter.getVulnerabilities())
        {
            System.out.println("- " + v);
        }

        System.out.println("Werewolf Vulnerabilities:");
        for(Vulnerabilty w : werewolf.getVulnerabilities())
        {
            System.out.println("- " + w);
        }

        System.out.println("Zombie Vulnerabilities:");
        for(Vulnerabilty z : zombie.getVulnerabilities())
        {
            System.out.println("- " + z);
        }
    }
}
