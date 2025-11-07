//////////////////////////////////////////////////////////////////////////////
//                   ALL STUDENTS COMPLETE THESE SECTIONS
// Title:              Bandit.java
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
import java.util.Random;

/**
 * Concrete class 
 */
public class Bandit extends Humanoid 
{
    private static final Random random = new Random();
    private static final double AXE_VITALITY_WEIGHT = 0.65;
    private static final double AXE_INTELLIGENCE_WEIGHT = 0.35;
    private static final double AXE_SPEED_PENALTY = 0.1;

    private static final double CROSSBOW_VITALITY_WEIGHT = 0.25;
    private static final double CROSSBOW_INTELLIGENCE_WEIGHT = 0.5;
    private static final double CROSSBOW_SPEED_WEIGHT = 0.25;

    private static final double SHIELD_ARMOR_WEIGHT = 0.7;
    private static final double SHIELD_VITALITY_WEIGHT = 0.2;
    private static final double SHIELD_SPEED_WEIGHT = 0.1;
    private static final double SHIELD_INTELLIGENCE_PENALTY = 0.2;

    private static final double CRITICAL_HIT_THRESHOLD = 0.6;
    private static final double STRIKE_MIN_OFFSET = 0.15;
    private static final double STRIKE_MAX_OFFSET = 0.25;

    private static final int REST_VITALITY_GAIN = 30;
    
    private static final int ARMORY_EFFECT_COUNT = 3;
    private static final int SPEED_BOOST = 2;


    /**
     * No-arg constructor of Bandit calling No-arg constructor in Humanoids
     */
    public Bandit() 
    {
        super();
    }
    
    /**
     * Parameterized constructor for Bandit
     *
     * @param armor level of armor
     * @param vitality health of monster
     * @param speed speed of monster
     * @param intelligence number of intelligences
     * @param weapon type of weapon
     */
    public Bandit(int armor, int vitality, double speed, int intelligence, 
        String weapon) 
    {
        super(armor, vitality, speed, intelligence, weapon);
    }
    
    /**
     * Override rest() in supperclass Humanoid
     */
    @Override
    public void rest() 
    {
        setVitality(getVitality() + REST_VITALITY_GAIN);
    }

    /**
     * Override calculatePower() in supperclass Humanoid
     * @return double value
     */
    @Override
    public double calculatePower() 
    {
        double power = 0;
        String weapon = getWeapon();
        
        if ("Axe".equals(weapon)) 
        {
            power = AXE_VITALITY_WEIGHT * getVitality() 
                + AXE_INTELLIGENCE_WEIGHT * getIntelligence() 
                - AXE_SPEED_PENALTY * getSpeed();
        } 
        else if ("Crossbow".equals(weapon)) 
        {
            power = CROSSBOW_VITALITY_WEIGHT * getVitality() 
                + CROSSBOW_INTELLIGENCE_WEIGHT * getIntelligence() 
                + CROSSBOW_SPEED_WEIGHT * getSpeed();
        } 
        else if ("Shield".equals(weapon)) 
        {
            power = SHIELD_ARMOR_WEIGHT * getArmor() 
                + SHIELD_VITALITY_WEIGHT * getVitality() 
                + SHIELD_SPEED_WEIGHT * getSpeed() 
                - SHIELD_INTELLIGENCE_PENALTY * getIntelligence();
        }
        
        if (random.nextDouble() > CRITICAL_HIT_THRESHOLD) 
        {
            power *= SPEED_BOOST;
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
        double min = power - STRIKE_MIN_OFFSET * getIntelligence();
        double max = power + STRIKE_MAX_OFFSET * getIntelligence();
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
        return new String[]{"Axe", "Crossbow", "Shield", "Stick"};
    }
    
    /**
     * Override applyArmoryEffect in supperclass Humanoid
     */
    @Override
    public void applyArmoryEffect()
    {
        super.applyArmoryEffect();
        
        int choice = random.nextInt(ARMORY_EFFECT_COUNT);
        switch (choice) 
        {
            case 0:
                setArmor(getArmor() * SPEED_BOOST);
                break;
            case 1:
                setVitality(getVitality() * SPEED_BOOST);
                break;
            case SPEED_BOOST:
                setSpeed(getSpeed() * SPEED_BOOST);
                break;
        }
    }
}