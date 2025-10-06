public class Zombie extends HorrorCharacter
{

    /**
     *
     * @param name
     * @param health
     * @param vulnerabilities
     */
    public Zombie(String name, int health, Vulnerabilty[] vulnerabilities)
    {
        super(name, health, vulnerabilities = new Vulnerabilty[]{Vulnerabilty.SUNLIGHT, Vulnerabilty.FIRE});
    }

    /**
     * Shows basic attack when called
     * and different attack when called
     * after the transform method
     */
    @Override
    public void attack()
    {
        System.out.println("Zombies uses infected slash");
    }

    /**
     * Simple message to show
     * the monster retreated
     */
    @Override
    public void flee()
    {
        System.out.println("Zombie returns underground");
    }

}
