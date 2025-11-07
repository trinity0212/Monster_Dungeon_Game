//////////////////////////////////////////////////////////////////////////////
//                   ALL STUDENTS COMPLETE THESE SECTIONS
// Title:              Assignment8.java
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
 * Tester class for Programming Assignment 8
 */
public class Testers
{
    public static final int TWO = 2;

    public static final int BANDIT_ARMOR = 50;
    public static final int BANDIT_VITALITY = 100;
    public static final int BANDIT_RESISTANCE = 20;
    public static final int BANDIT_STRENGTH = 80;
    public static final String BANDIT_WEAPON = "Axe";

    public static final int JUBILEX_ARMOR = 100;
    public static final int JUBILEX_VITALITY = 200;
    public static final int JUBILEX_RESISTANCE = 10;
    public static final int JUBILEX_STRENGTH = 50;
    public static final int JUBILEX_VOLUME = 30;

    public static final int OCHRE_ARMOR = 30;
    public static final int OCHRE_VITALITY = 150;
    public static final int OCHRE_RESISTANCE = 15;
    public static final int OCHRE_STRENGTH = 40;
    public static final int OCHRE_VOLUME = 25;

    public static final int DOPPEL_ARMOR = 50;
    public static final int DOPPEL_VITALITY = 100;
    public static final int DOPPEL_RESISTANCE = 20;
    public static final int DOPPEL_STRENGTH = 80;
    public static final String DOPPEL_WEAPON = "Staff";

    public static final int DOPPEL2_ARMOR = 40;
    public static final int DOPPEL2_VITALITY = 120;
    public static final int DOPPEL2_RESISTANCE = 25;
    public static final int DOPPEL2_STRENGTH = 70;
    public static final String DOPPEL2_WEAPON = "Dagger";
    
    /**
     * Runs unit tests for the aircraft classes.
     * @param args Strings of code
     */
    public static void main(String[] args) 
    {
        if (unitTests()) {
            System.out.println("All tests passed!");
        } else {
            System.out.println("Some tests failed!");
        }
    }
   
    /**
     * UnitTests
     *
     * @return Boolean Passed or Not
     */
    public static boolean unitTests() 
    {
        boolean allTestsPassed = true;

        // Test 1: Doppelganger clone()
        System.out.println("\n=== Test 1: Doppelganger clone() ===");
        allTestsPassed = allTestsPassed && testClone();

        // Test 2: Monster compareTo()
        System.out.println("\n=== Test 2: Monster compareTo() ===");
        allTestsPassed = allTestsPassed && testCompareTo();

        // Test 3: Dungeon calculateBettingOdds()
        System.out.println("\n=== Test 3: calculateBettingOdds() ===");
        allTestsPassed = allTestsPassed && testCalculateBettingOdds();

        // Test 4: Dungeon armory()
        System.out.println("\n=== Test 4: armory() ===");
        allTestsPassed = allTestsPassed && testArmory();

        // Test 5: Dungeon showdown()
        System.out.println("\n=== Test 5: showdown() ===");
        allTestsPassed = allTestsPassed && testShowdown();

        return allTestsPassed;
    }

    /**
     * testClone
     *
     * @return boolean True or Not
     */
    private static boolean testClone() 
    {
        try {
            Doppelganger original = new Doppelganger(DOPPEL_ARMOR,  
                DOPPEL_VITALITY, DOPPEL_RESISTANCE,DOPPEL_STRENGTH, 
                DOPPEL_WEAPON);
            Doppelganger clone = original.clone();
            System.out.println("Original: " + original);
            System.out.println("Clone: " + clone);
            return clone.getArmor() == original.getArmor() && 
                   clone.getVitality() == original.getVitality();
        } catch (Exception e) {
            System.out.println("FAIL: " + e.getMessage());
            return false;
        }
    }

    /**
     * testCompareTo
     *
     * @return boolean True or Not
     */
    private static boolean testCompareTo() 
    {
        Bandit bandit = new Bandit(BANDIT_ARMOR, BANDIT_VITALITY, 
                BANDIT_RESISTANCE, BANDIT_STRENGTH, BANDIT_WEAPON);
        Jubilex jubilex = new Jubilex(JUBILEX_ARMOR, JUBILEX_VITALITY, 
                JUBILEX_RESISTANCE, JUBILEX_STRENGTH, JUBILEX_VOLUME);
        int result = bandit.compareTo(jubilex);
        System.out.println("Comparison result: " + result);
        return result != 0;
    }

    /**
     * testCalculateBettingOdds
     *
     * @return boolean True or Not
     */
    private static boolean testCalculateBettingOdds() 
    {
        Bandit bandit = new Bandit(BANDIT_ARMOR, BANDIT_VITALITY, 
                BANDIT_RESISTANCE, BANDIT_STRENGTH, BANDIT_WEAPON);
        Ochre ochre = new Ochre(OCHRE_ARMOR, OCHRE_VITALITY,
                OCHRE_RESISTANCE,OCHRE_STRENGTH, OCHRE_VOLUME);
        double odds = Dungeon.calculateBettingOdds(bandit, ochre);
        System.out.println("Betting odds: " + odds);
        return odds > 0;
    }

    /**
     * testArmory
     *
     * @return boolean True or Not
     */
    private static boolean testArmory() 
    {
        Jubilex jubilex = new Jubilex(JUBILEX_ARMOR, JUBILEX_VITALITY, 
                JUBILEX_RESISTANCE, JUBILEX_STRENGTH, JUBILEX_VOLUME);
        System.out.println("Before: " + jubilex);
        Dungeon.armory(jubilex);
        System.out.println("After: " + jubilex);
        return jubilex.getVolume() == JUBILEX_ARMOR;
    }

    /**
     * testShowdown
     *
     * @return boolean True or Not
     */
    private static boolean testShowdown() 
    {
        Bandit bandit = new Bandit(BANDIT_ARMOR, BANDIT_VITALITY, 
                BANDIT_RESISTANCE, BANDIT_STRENGTH, BANDIT_WEAPON);
        Doppelganger doppel = new Doppelganger(DOPPEL2_ARMOR, DOPPEL2_VITALITY, 
                DOPPEL2_RESISTANCE,DOPPEL2_STRENGTH ,DOPPEL2_WEAPON);
        int result = Dungeon.showdown(bandit, doppel);
        System.out.println("Showdown result: " + result);
        return result >= 0 && result <= TWO;
    }
}
