//////////////////////////////////////////////////////////////////////////////
//                   ALL STUDENTS COMPLETE THESE SECTIONS
// Title:              Dungeon.java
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
 * concrete class
 */
public class Dungeon {

    private final static double ZERO_EIGHT = 0.8;
    private final static double ONE_TWO = 1.2;
    private final static int SPACING = 17;
    private final static int TWO = 2;
    private final static String LEFT = "Left";
    private final static String RIGHT = "Right";

    /**
     * Private constructor
     */
    private Dungeon() 
    {
    }
    
    /**
     * calculate betting odds
     * @param monster1 Monster type 1
     * @param monster2 Monster type2
     * @return double 
     */
    public static double calculateBettingOdds
    (Monster monster1, Monster monster2) 
    {
        double power1 = monster1.calculatePower();
        double power2 = monster2.calculatePower();
        double probability = power1 / (power1 + power2);
        double odds = probability / (1 - probability);
        
        int comparison = monster1.compareTo(monster2);
        if (comparison < 0) {
            odds *= ZERO_EIGHT;
        } else if (comparison > 0) {
            odds *= ONE_TWO;
        }
        
        return odds;
    }

    /**
     * armory()
     * 
     * @param monster monster type 1
     */
    public static void armory(Monster monster) 
    {
        monster.applyArmoryEffect();
    }

    /**
     * showdown
     * @param monster1 monster type 1
     * @param monster2 monster type2
     * @return integer damage
     */
    public static int showdown(Monster monster1, Monster monster2) 
    {
        int round = 0;
        boolean poisoned = false;

        while (monster1.isAlive() && monster2.isAlive()) 
        {
            printRound(round);
            printBothMonsters(monster1, monster2);

            monster1.performSpecialAbility(monster2);
            monster2.performSpecialAbility(monster1);

            int damage1 = monster1.attack(monster2);
            printAttack(LEFT, damage1);
            
            int damage2 = monster2.attack(monster1);
            printAttack(RIGHT, damage2);

            poisoned = 
                poisoned || monster1.isPoisoned() || monster2.isPoisoned();

            if (!monster1.isAlive()) {
                monster1.handleDeathrattle();
            }
            if (!monster2.isAlive()) {
                monster2.handleDeathrattle();
            }

            if (monster1.isAlive()) {
                monster1.rest();
            }
            if (monster2.isAlive()) {
                monster2.rest();
            }

            round++;
        }

        printFinalStats(monster1, monster2, poisoned);

        if (!monster1.isAlive() && !monster2.isAlive()) 
        {
            printTieGame();
            return 0;
        } 
        else if (monster1.isAlive()) 
        {
            printWinner(LEFT);
            return 1;
        } 
        else 
        {
            printWinner(RIGHT);
            return TWO;
        }
    }
    /**
     * printBothMonsters
     * @param monster1 monster type1
     * @param monster2 monster type2
     */
    public static void printBothMonsters(Monster monster1, Monster monster2) 
    {
        int ageSpacing = calcSpacing(Integer.toString(monster1.getArmor()));
        int healthSpacing = calcSpacing(Integer.toString(monster1.getArmor()));
        int strSpacing = 
            calcSpacing(String.format("%.2f", monster1.getSpeed()));
        int monsterSpacing = calcSpacing(monster1.getClass().getName());
        
        String str = String.format("%s)%s(%s\n" +
            "---%s---\n" +
            "A:%d %s A:%d\n" +
            "V:%d %s V:%d\n" +
            "S:%.2f %s S:%.2f\n", 
            monster1.getClass().getName(),
            " ".repeat(monsterSpacing),
            monster2.getClass().getName(),
            " ".repeat(SPACING),
            monster1.getArmor(),
            " ".repeat(ageSpacing),
            monster2.getArmor(),
            monster1.getVitality(),
            " ".repeat(healthSpacing),
            monster2.getVitality(),
            monster1.getSpeed(),
            " ".repeat(strSpacing),
            monster2.getSpeed());
        
        System.out.println(str);
    }
    /**
     * Spacing
     * @param str String 
     * @return integer
     */
    public static int calcSpacing(String str) 
    {
        int totalWidth = SPACING;
        int str1Width = str.length();
        int spacing = (totalWidth - str1Width);
        return Math.max(spacing, 0);
    }
    /**
     * Round
     * @param round rounded
     */
    public static void printRound(int round) 
    {
        System.out.println();
        System.out.println("Round " + round + ":");
    }
    /**
     * sideBarss
     * @param side side bars
     * @param damage damage number
     */
    public static void printAttack(String side, int damage) 
    {
        System.out.printf("%s does %d damage!\n", side, damage);
    }
    /**
     * finalstats
     * @param monster1 monster type1
     * @param monster2 monster type2
     * @param poisoned status
     */
    public static void printFinalStats
    (Monster monster1, Monster monster2, boolean poisoned) 
    {
        System.out.println();
        printBothMonsters(monster1, monster2);
        if (poisoned) 
        {
            System.out.println("A monster was poisoned.");
        }
    }
    /**
     * print tie
     */
    public static void printTieGame() 
    {
        System.out.println("---GAME OVER---");
        System.out.println("TIE: Both monsters died!");
    }
    /**
     * Winner
     * @param side side bar
     */
    public static void printWinner(String side) 
    {
        System.out.println("---GAME OVER---");
        System.out.println(side + " monster wins!");
    }
}