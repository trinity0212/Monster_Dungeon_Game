//////////////////////////////////////////////////////////////////////////////
//                   ALL STUDENTS COMPLETE THESE SECTIONS
// Title:              Humanoid.java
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
public abstract class Humanoid extends Monster 
{
    private int intelligence;
    private String weapon;

    /**
     * No-arg constructor of humanoid calling No-arg constructor in monster
     */
    protected Humanoid() 
    {
        super();
        this.intelligence = 0;
        this.weapon = null;
    }

    /**
     * Parameterized constructor
     *
     * @param armor level of armor
     * @param vitality health of monster
     * @param speed speed of monster
     * @param intelligence number of intelligences
     * @param weapon type of weapon
     */
    protected Humanoid(int armor, int vitality, 
        double speed, int intelligence, String weapon) 
    {
        super(armor, vitality, speed);
        this.intelligence = intelligence;
        this.weapon = weapon;
    }

    /**
     * Gets the intelligence
     *
     * @return intelligence
     */
    public int getIntelligence() 
    {
        return intelligence;
    }

    /**
     * Gets the weapon type
     *
     * @return weapon type
     */
    public String getWeapon() 
    {
        return weapon;
    }

    /**
     * Sets intelligence
     *
     * @param intelligence level of intelligence
     */
    public void setIntelligence(int intelligence) 
    {
        this.intelligence = intelligence;
    }

    /**
     * Sets weapon
     *
     * @param weapon type of weapon
     */
    public void setWeapon(String weapon) 
    {
        this.weapon = weapon;
    }

    /**
     * Abstract method waiting to be implemented in subclasses
     *
     * @param monster type of monster
     * @return damga 
     */
    public abstract int strike(Monster monster);

    /**
     * Abstract method waiting to be implemented in subclasses
     * 
     * @return String[] array list of weapons
     */
    protected abstract String[] getAvailableWeapons();

    /**
     * Override applyArmoryEffect in supperclass Humanoid
     */
    @Override
    public void applyArmoryEffect() {
        String[] weapons = getAvailableWeapons();
        if (weapons != null && weapons.length > 0) {
            int randomIndex = (int)(Math.random() * weapons.length);
            setWeapon(weapons[randomIndex]);
        }
    }

    /**
     * Override heandleDeathrattle()
     * @return boolean
     */
    @Override
    public boolean handleDeathrattle() {
        return false;
    }
}