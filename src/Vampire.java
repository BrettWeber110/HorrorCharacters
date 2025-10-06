public class Vampire extends HorrorCharacter implements Transformable
{
    private boolean transformed;

    /**
     * @param name
     * @param health
     * @param vulnerabilities
     */
    public Vampire(String name, int health, Vulnerabilty[] vulnerabilities)
    {
        super(name, health, vulnerabilities = new Vulnerabilty[]{Vulnerabilty.SUNLIGHT, Vulnerabilty.HOLY_WATER});
        transformed = false;
    }

    /**
     * Shows basic attack when called
     * and different attack when called
     * after the transform method
     */
    @Override
    public void attack() {
        if (transformed == true)
            System.out.println("Vampire uses claw slash");
        else
            System.out.println("Vampire uses blood drain");
    }

    /**
     * Simple message to show
     * the monster retreated
     */
    @Override
    public void flee()
    {
        System.out.println("Vampire flies away");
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
        System.out.println("Vampire transforms into a bat");
        transformed = !transformed;
    }
}
