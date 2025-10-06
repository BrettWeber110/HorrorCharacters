public abstract class HorrorCharacter
{
    private String name;
    private int health;
    private Vulnerabilty[] vulnerabilities;

    /**
     *
     * @param name
     * @param health
     * @param vulnerabilities
     */
    public HorrorCharacter(String name, int health, Vulnerabilty[] vulnerabilities)
    {
        this.name = name;
        this.health = health;
        this.vulnerabilities = vulnerabilities = new Vulnerabilty[]{};
    }

    /**
     * abstract methods to be overridden in subclasses
     */

    public abstract void attack();

    public abstract void flee();

    public Vulnerabilty[] getVulnerabilities()
    {
        return vulnerabilities;
    }
}
