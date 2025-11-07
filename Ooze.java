//////////////////////////////////////////////////////////////////////////////
//                   ALL STUDENTS COMPLETE THESE SECTIONS
// Title:              Ooze.java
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
public abstract class Ooze extends Monster {
    
    private int volume;
    private int acidity;
    private final static int TWO = 2;
    
    /**
     * No-arg constructor of Ooze calling No-arg constructor in Monster
     */
    protected Ooze() 
    {
        super();
        this.volume = 0;
        this.acidity = 0;
    }

    /**
     * Parameterized constructor
     *
     * @param armor level of armor
     * @param vitality health of monster
     * @param speed speed of monster
     * @param volume size of monster
     * @param acidity level of acidity 
     */
    protected Ooze(int armor, int vitality, double speed, 
        int volume, int acidity) 
    {
        super(armor, vitality, speed);
        this.volume = volume;
        this.acidity = acidity;
    }


    /**
     * Gets the size
     *
     * @return size
     */
    public int getVolume() 
    {
        return volume;
    }

    /**
     * Gets the acidity
     *
     * @return acidity
     */
    public int getAcidity() 
    {
        return acidity;
    }

    /**
     * Sets volume
     *
     * @param volume volume of monster
     */
    public void setVolume(int volume) 
    {
        this.volume = volume;
    }

    /**
     * Sets acidity level
     *
     * @param acidity level of acidity
     */
    public void setAcidity(int acidity) 
    {
        this.acidity = acidity;
    }

    /**
     * abstract corrode in ooze to be implemented in subclass
     * @return boolean
     */
    public abstract boolean corrode();

    /**
     * override special apbility in monster
     * @param target ability on target
    */
    @Override
    public void performSpecialAbility(Monster target) 
    {
        if (corrode()) {
            if (target.getArmor() > 0) 
            {
                target.setArmor(0);
            } 
            else 
            {
                target.applyPoison();
            }
        }
    }

    /**
     * override abstract in monster
     */
    @Override
    public void applyArmoryEffect() 
    {
        setVolume(volume * TWO);
    }

    /**
     * override abstract in monster 
     * @return boolean
     */
    @Override
    public boolean handleDeathrattle() 
    {
        return false;
    }

}
