public class Character {
    private String name;
    private boolean alive; //True = alive; False = dead
    private String identity;
    private boolean sex; //True = male; False = female
    private String universe;
    private int appearances;
    private String alignment;

    public Character(String name, boolean alive, String identity, boolean sex, String universe, int appearances, String alignment) {
        this.name = name;
        this.alive = alive;
        this.identity = identity;
        this.sex = sex;
        this.universe = universe;
        this.appearances = appearances;
        this.alignment = alignment;
    }

    public int getAppearances() {
        return appearances;
    }

    public boolean isAlive() {
        return alive;
    }

    public boolean isSex() {
        return sex;
    }

    public String getIdentity() {
        return identity;
    }

    public String getAlignment() {
        return alignment;
    }

    public String getName() {
        return name;
    }

    public String getUniverse() {
        return universe;
    }

    @Override
    public String toString() {
        String sSex= "";
        String aAlive = "";

        if (sex) {
            sSex = "Male";
        } else {
            sSex = "Female";
        }
        if (alive) {
            aAlive = "Alive";
        } else {
            aAlive = "Dead";
        }

        return name+", "+identity+", "+alignment+", "+sSex+", "+aAlive+", "+appearances+", "+universe;
    }
}
