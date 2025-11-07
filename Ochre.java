//////////////////////////////////////////////////////////////////////////////
//                   ALL STUDENTS COMPLETE THESE SECTIONS
// Title:              Ochre.java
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
import java.util.ArrayList;
import java.util.Random;
/**
 * concrete class
 */
public class Ochre extends Ooze implements Cloneable 
{
    private ArrayList<Ochre> clones;
    private static final Random random = new Random();
    private static final int CLONE_VOLUME_DIVISOR = 2;
    private static final int MAX_CLONES_RANDOM_BOUND = 6; 

    private static final int REST_ARMOR_INCREASE = 20;

    private static final double POWER_VITALITY_WEIGHT = 0.7;
    private static final double POWER_VOLUME_WEIGHT = 0.35;

    private static final double MAIN_CORRODE_PROBABILITY = 0.095;

    private static final double ATTACK_MIN_VOLUME_MULTIPLIER = 0.5;

    
    /**
     * No-arg constructor of Ochre calling No-arg constructor in ooze
     */
    public Ochre() 
    {
        super();
        this.clones = new ArrayList<>();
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
    public Ochre(int armor, int vitality, double speed, int volume, int acidity)
    {
        super(armor, vitality, speed, volume, acidity);
        this.clones = new ArrayList<>();
    }

    /**
     * Override clone() in supperclass Ooze
     * @return ochre
     */
    @Override
    protected Ochre clone() throws CloneNotSupportedException 
    {
        if (getVolume() == 1) 
        {
            throw new CloneNotSupportedException(
                    "Cannot clone - volume is 1");
        }
        
        int newVolume = getVolume() / CLONE_VOLUME_DIVISOR;
        setVolume(newVolume); 
        
        return new Ochre(getArmor(), getVitality(), getSpeed(), 
            newVolume, getAcidity());
    }

    /**
     * Override getclones()
     * @return clones
     */
    public ArrayList<Ochre> getClones() 
    {
        return clones;
    }

    /**
     * Override isAlive()
     * @return boolean
     */
    @Override
    public boolean isAlive() 
    {
        return getVitality() > 0 || !clones.isEmpty();
    }

    /**
     * Override rest()
     */
    @Override
    public void rest() 
    {
        setArmor(getArmor() + REST_ARMOR_INCREASE);
        for (Ochre clone : clones) 
        {
            clone.rest();
        }
    }

    /**
     * Override calculatePower() in supperclass Humanoid
     * @return double value
     */
    @Override
    public double calculatePower() 
    {
        double power = POWER_VITALITY_WEIGHT * getVitality() 
            + POWER_VOLUME_WEIGHT * getVolume() 
            + getAcidity();
        
        for (Ochre clone : clones) 
        {
            power += clone.calculatePower();
        }
        
        return power;
    }

    /**
     * Override corrode in ooze
     * @return boolean
     */
    @Override
    public boolean corrode() 
    {
        // Check main instance
        if (random.nextDouble() <= MAIN_CORRODE_PROBABILITY) 
        {
            return true;
        }
        
        // Check clones
        for (Ochre clone : clones) 
        {
            if (clone.corrode()) 
            {
                return true;
            }
        }
        
        return false;
    }

    /**
     * Override attack() in supperclass Humanoid
     * @param monster type of monster
     * @return damage of attack
     */
    @Override
    public int attack(Monster monster) 
    {
        double power = calculatePower();
        double min = power - ATTACK_MIN_VOLUME_MULTIPLIER * getVolume();
        double max = power + ATTACK_MIN_VOLUME_MULTIPLIER * getVolume();
        double range = max - min;
        double strikeValueDouble = min + random.nextDouble() * range;
        int strikeValue = (int) Math.floor(strikeValueDouble);
        
        if (strikeValue <= 0) 
        {
            return 0;
        }
        
        int armor = monster.getArmor();
        if (strikeValue < armor) 
        {
            monster.setArmor(armor - strikeValue);
        } 
        else 
        {
            int damage = strikeValue - armor;
            monster.setVitality(monster.getVitality() - damage);
            monster.setArmor(0);
        }
        
        return strikeValue;
    }

    /**
     * Override applyArmoryEffect in supperclass ooze
     */
    @Override
    public void applyArmoryEffect() 
    {
        super.applyArmoryEffect(); 
        
        int numClones = random.nextInt(MAX_CLONES_RANDOM_BOUND);
        try 
        {
            for (int i = 0; i < numClones; i++) 
            {
                clones.add(this.clone());
            }
        } 
        catch (CloneNotSupportedException e) 
        {
            System.err.println("Clone failed: " + e.getMessage());
        }
    }

    /**
     * Override heandleDeathrattle()
     * @return boolean
     */
    @Override
    public boolean handleDeathrattle() 
    {
        if (getVitality() <= 0 && !clones.isEmpty()) 
        {
            Ochre firstClone = clones.remove(0);
            setArmor(firstClone.getArmor());
            setVitality(firstClone.getVitality());
            setSpeed(firstClone.getSpeed());
            setVolume(firstClone.getVolume());
            setAcidity(firstClone.getAcidity());
            clearPoison();
            return true;
        }
        return false;
    }

}