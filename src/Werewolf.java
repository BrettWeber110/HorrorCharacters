public class Werewolf extends HorrorCharacter implements Transformable
{
    boolean transformed;

    /**
     *
     * @param name
     * @param health
     * @param vulnerabilities
     */
    public Werewolf(String name, int health, Vulnerabilty[] vulnerabilities)
    {
        super(name, health, vulnerabilities = new Vulnerabilty[]{Vulnerabilty.SILVER, Vulnerabilty.FIRE});
        transformed = false;
    }


    /**
     * Shows basic attack when called
     * and different attack when called
     * after the transform method
     */
    @Override
    public void attack()
    {
        if(transformed == true)
            System.out.println("Werewolf uses bite");
        else
            System.out.println("Werewolf uses rip and tear");
    }

    /**
     * Simple message to show
     * the monster retreated
     */
    @Override
    public void flee()
    {
        System.out.println("Werewolf scurries away");
    }

    /**
     * Sends out message to tell
     * the user the monster transformed
     * and toggles on the transformed attribute
     * so the monsters attack will be different
     */
    @Override
    public void transform()
    {
        System.out.println("Werewolf transforms into a wolf");
        transformed = true;
    }
}
