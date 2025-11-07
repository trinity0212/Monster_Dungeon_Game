//////////////////////////////////////////////////////////////////////////////
//                   ALL STUDENTS COMPLETE THESE SECTIONS
// Title:              Jubilex.java
// Files:              Monster.java, Dungeon.java, Assignment8.java,
//                     Humanoid.java, Ooze.java,Bandit.java, 
//                     Doppelganger.java, Jubilex.java, Ochre.javas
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
 * concrete class extending ooze
 */
public class Jubilex extends Ooze 
{
    private static final Random random = new Random();
    private static final int REST_ARMOR_INCREASE = 10000;

    private static final double POWER_VITALITY_MULTIPLIER = 70.0;
    private static final double POWER_VOLUME_MULTIPLIER = 350.0;
    private static final double POWER_ACIDITY_MULTIPLIER = 100.0;
    private static final double POWER_CRITICAL_THRESHOLD = 0.01;
    private static final double POWER_CRITICAL_MULTIPLIER = 100.0;

    private static final double CORRODE_SUCCESS_PROBABILITY = 0.95;

    private static final double ATTACK_MIN_VOLUME_MULTIPLIER = 0.005;
    private static final double ATTACK_MAX_VOLUME_MULTIPLIER = 0.5;

    private static final int ARMORY_EFFECT_OPTIONS = 3;
    private static final int SPEED_BOOST = 2;

    /**
     * No-arg constructor of Jubilex calling No-arg constructor in ooze
     */
    public Jubilex() 
    {
        super();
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
    public Jubilex(int armor, int vitality, double speed, int volume, 
        int acidity) 
    {
        super(armor, vitality, speed, volume, acidity);
    }

    /**
     * Override rest()
     */
    @Override
    public void rest() 
    {
        setArmor(getArmor() + REST_ARMOR_INCREASE);
    }

    /**
     * Override calculatePower() in supperclass Ooze
     * @return double value
     */
    @Override
    public double calculatePower() 
    {
        double power = POWER_VITALITY_MULTIPLIER * getVitality() 
            + POWER_VOLUME_MULTIPLIER * getVolume() 
            + POWER_ACIDITY_MULTIPLIER * getAcidity();
        
        if (random.nextDouble() > POWER_CRITICAL_THRESHOLD) 
        {
            power *= POWER_CRITICAL_MULTIPLIER;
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
        return random.nextDouble() <= CORRODE_SUCCESS_PROBABILITY;
    }

    /**
     * Override attack() in supperclass Ooze
     * @param monster type of monster
     * @return damage of attack
     */
    @Override
    public int attack(Monster monster) 
    {
        double power = calculatePower();
        double min = power - ATTACK_MIN_VOLUME_MULTIPLIER * getVolume();
        double max = power + ATTACK_MAX_VOLUME_MULTIPLIER * getVolume();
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
     * Override applyArmoryEffect in supperclass Ooze
     */
    @Override
    public void applyArmoryEffect() 
    {
        super.applyArmoryEffect(); 
        
        int choice = random.nextInt(ARMORY_EFFECT_OPTIONS);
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
