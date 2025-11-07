//////////////////////////////////////////////////////////////////////////////
//                   ALL STUDENTS COMPLETE THESE SECTIONS
// Title:              Monster.java
// Files:              Monster.java, Dungeon.java, Assignment8.java,
//                     Humanoid.java, Ooze.java,Bandit.java, 
//                     Doppelganger.java, Julibex.java, Ochre.javas
// Quarter:            CSE 11 Spring 2025
//
// Author:             Trinity SHI
// Email:              yus100@ucsd.edu
// Instructor's Name:  Professor Ochoa.
//
//////////////////// STUDENTS WHO GET HELP FROM OTHER THAN THEIR PARTNER //////
//                   must fully acknowledge and credit those sources of help.
//                   Instructors and TAs do not have to be credited here,
//                   but roommates, relatives, strangers, etc do.
//
// Persons:          None.
//
// Online sources:   None.
//////////////////////////// 80 columns wide //////////////////////////////////
/**
 * abstract class
 */
public abstract class Monster implements Comparable<Monster> 
{
    private int armor;
    private int vitality;
    private double speed;
    protected boolean poisoned;
    private final static double THREE = 3.0;


    /**
     * No-arg constructor of Monster
     */
    protected Monster() 
    {
        this.armor = 0;
        this.vitality = 0;
        this.speed = 0.0;
        this.poisoned = false;
    }

    /**
     * Parameterized constructor
     *
     * @param armor level of armor
     * @param vitality health of monster
     * @param speed speed of monster
     */
    protected Monster(int armor, int vitality, double speed) 
    {
        this.armor = armor;
        this.vitality = vitality;
        this.speed = speed;
        this.poisoned = false;
    }

    /**
     * Gets the armor
     *
     * @return armor
     */
    public int getArmor() 
    {
        return armor;
    }

    /**
     * Gets the health
     *
     * @return health
     */
    public int getVitality() 
    {
        return vitality;
    }

    /**
     * Gets the speed
     *
     * @return speed
     */
    public double getSpeed() 
    {
        return speed;
    }

    /**
     * Gets the status
     *
     * @return status
     */
    public boolean isPoisoned() 
    {
        return poisoned;
    }

    /**
     * Sets armor
     *
     * @param armor type of armor
     */
    public void setArmor(int armor) 
    {
        this.armor = armor;
    }

    /**
     * Sets health bar
     *
     * @param vitality health
     */
    public void setVitality(int vitality) 
    {
        this.vitality = vitality;
    }

    /**
     * Sets speed
     *
     * @param speed speed of running away
     */
    public void setSpeed(double speed) 
    {
        this.speed = speed;
    }

    /**
     * applyPoison 
     */
    public void applyPoison() 
    {
        poisoned = true;
    }
    /**
     * removePoison 
     */
    public void clearPoison() 
    {
        poisoned = false;
    }
    /**
     * is Alive()
     * @return Alive or not
     */
    public boolean isAlive() 
    {
        return vitality > 0;
    }

    /**
     * special apbility
     * @param target ability on target
     */
    public void performSpecialAbility(Monster target) 
    {

    }

    /**
     * override compareTo in comparable
     * @param other other obj
     * @return integer
     */
    @Override
    public int compareTo(Monster other) 
    {
        double thisAvg = (armor + vitality + speed) / THREE;
        double otherAvg = (other.armor + other.vitality + other.speed) / THREE;
        return Double.compare(thisAvg, otherAvg);
    }

    /**
     * override toString in comparable
     * @return String
     */
    @Override
    public String toString() {
        return "(" + getClass().getName() + ")" + " armor: " + getArmor()
                + "; vitality: " + getVitality() + "; speed: " + getSpeed();
    }

    /**
     * Abstract rest()
     */
    public abstract void rest();
    /**
     * abstrac calculatePower() 
     * @return double value
     */
    public abstract double calculatePower();
    /**
     * abstract attack
     * @param monster type of monster
     * @return int
     */
    public abstract int attack(Monster monster);
    /**
     * abstract to be implemented
     */
    public abstract void applyArmoryEffect();
    /**
     * how to handle death rattle
     * @return boolean
     */
    public abstract boolean handleDeathrattle();
}
