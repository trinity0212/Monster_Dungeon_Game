//////////////////////////////////////////////////////////////////////////////
//                   ALL STUDENTS COMPLETE THESE SECTIONS
// Title:              Doppelganger.java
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
 * Concrete class 
 */
public class Doppelganger extends Humanoid implements Cloneable 
{
    private ArrayList<Doppelganger> clones;
    private static final Random random = new Random();
    private static final int REST_VITALITY_GAIN = 10;

    private static final double STAFF_VITALITY_WEIGHT = 0.35;
    private static final double STAFF_INTELLIGENCE_WEIGHT = 0.3;
    private static final double STAFF_SPEED_PENALTY = 0.6;

    private static final double DAGGER_VITALITY_WEIGHT = 0.05;
    private static final double DAGGER_INTELLIGENCE_WEIGHT = 0.15;
    private static final double DAGGER_SPEED_WEIGHT = 0.8;

    private static final double RAPIER_ARMOR_WEIGHT = 0.4;
    private static final double RAPIER_INTELLIGENCE_WEIGHT = 0.2;
    private static final double RAPIER_SPEED_WEIGHT = 0.5;

    private static final double STRIKE_INTELLIGENCE_RANGE = 0.5;
    private static final int MAX_CLONES_RANDOM_BOUND = 6;

    /**
     * No-arg constructor of Doppelganger calling No-arg constructor Humanoids
     */
    public Doppelganger() 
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
     * @param intelligence number of intelligences
     * @param weapon type of weapon
     */
    public Doppelganger(int armor, int vitality, double speed, 
        int intelligence, String weapon) 
    {
        super(armor, vitality, speed, intelligence, weapon);
        this.clones = new ArrayList<>();
    }

    /**
     * Override clone() in supperclass Humanoid
     * @return doppelganger
     */
    @Override
    protected Doppelganger clone() throws CloneNotSupportedException 
    {
        return new Doppelganger(getArmor(), getVitality(), getSpeed(), 
                              getIntelligence(), getWeapon());
    }

    /**
     * Override getclones()
     * @return clones
     */
    public ArrayList<Doppelganger> getClones() {
        return clones;
    }

    /**
     * Override isAlive()
     * @return boolean
     */
    @Override
    public boolean isAlive() {
        return getVitality() > 0 || !clones.isEmpty();
    }
    
    /**
     * Override rest()
     */
    @Override
    public void rest() {
        setVitality(getVitality() + REST_VITALITY_GAIN);
        for (Doppelganger clone : clones) {
            clone.rest();
        }
    }

    /**
     * Override calculatePower() in supperclass Humanoid
     * @return double value
     */
    @Override
    public double calculatePower() {
        double power = 0;
        String weapon = getWeapon();
        
        if ("Staff".equals(weapon)) 
        {
            power = STAFF_VITALITY_WEIGHT * getVitality() 
                + STAFF_INTELLIGENCE_WEIGHT * getIntelligence() 
                - STAFF_SPEED_PENALTY * getSpeed();
        } 
        else if ("Dagger".equals(weapon)) 
        {
            power = DAGGER_VITALITY_WEIGHT * getVitality() 
                + DAGGER_INTELLIGENCE_WEIGHT * getIntelligence() 
                + DAGGER_SPEED_WEIGHT * getSpeed();
        } else if ("Rapier".equals(weapon)) 
        {
            power = RAPIER_ARMOR_WEIGHT * getArmor() 
                + RAPIER_INTELLIGENCE_WEIGHT * getIntelligence() 
                + RAPIER_SPEED_WEIGHT * getSpeed();
        }
        
        for (Doppelganger clone : clones) 
        {
            power += clone.calculatePower();
        }
        
        return power;
    }

    /**
     * Override strike() in supperclass Humanoid
     * @param monster type of monster
     * @return damage caused
     */
    @Override
    public int strike(Monster monster) 
    {
        double power = calculatePower();
        double min = power - STRIKE_INTELLIGENCE_RANGE * getIntelligence();
        double max = power + STRIKE_INTELLIGENCE_RANGE * getIntelligence();
        double range = max - min;
        double strikeValueDouble = min + random.nextDouble() * range;
        int strikeValue = (int) Math.floor(strikeValueDouble);
        
        if (strikeValue <= 0) 
        {
            return 0;
        }
        
        int armor = monster.getArmor();
        if (strikeValue < armor) {
            monster.setArmor(armor - strikeValue);
        } else {
            int damage = strikeValue - armor;
            monster.setVitality(monster.getVitality() - damage);
            monster.setArmor(0);
        }
        
        return strikeValue;
    }

    /**
     * Override attack() in supperclass Humanoid
     * @param monster type of monster
     * @return damage of attack
     */
    @Override
    public int attack(Monster monster) 
    {
        return strike(monster);
    }

    /**
     * Override getAvailableWeapons in supperclass Humanoid
     * @return String[] array list of weapons
     */
    @Override
    protected String[] getAvailableWeapons() 
    {
        return new String[]{"Staff", "Dagger", "Rapier", "Stick"};
    }

    /**
     * Override applyArmoryEffect in supperclass Humanoid
     */
    @Override
    public void applyArmoryEffect() {
        super.applyArmoryEffect();
        
        int numClones = random.nextInt(MAX_CLONES_RANDOM_BOUND); 
        try {
            for (int i = 0; i < numClones; i++) {
                clones.add(this.clone());
            }
        } catch (CloneNotSupportedException e) {
            // Shouldn't happen since we implement Cloneable
            System.err.println("Clone failed: " + e.getMessage());
        }
    }

    /**
     * Override heandleDeathrattle()
     * @return boolean
     */
    @Override
    public boolean handleDeathrattle() {
        if (getVitality() <= 0 && !clones.isEmpty()) {
            Doppelganger firstClone = clones.remove(0);
            setArmor(firstClone.getArmor());
            setVitality(firstClone.getVitality());
            setSpeed(firstClone.getSpeed());
            setIntelligence(firstClone.getIntelligence());
            setWeapon(firstClone.getWeapon());
            clearPoison();
            return true;
        }
        return false;
    }

}