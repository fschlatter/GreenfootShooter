import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
import java.util.Random;
/**
 * Write a description of class Level here.
 * 
 * @author Fabian Schlatter 
 * @version 15.12.2023
 */
public class Level extends World
{
    // number values
    private int rnd;
    private int rndSpwn;
    private int score;
    // spawn amount values
    private double amount = 1;
    private double amountDivisor = 45;
    // spawn delay values
    private int delay = 2;
    private int delayDivisor = 30;
    private int delayOffset = 100;
    // upgrade score values
    private final int upgradeScore1 = 6; // def: 250  ; machinegun
    private final int upgradeScore2 = 3; // def: 125  ; flamethrower
    private final int upgradeScore3 = 12; // def: 500  ; energy orb
    private final int upgradeScore4 = 9; // def: 350  ; minigun
    // class values
    private Random rand = new Random();
    private Counter counter = new Counter("Score: ");
    private Player player = new Player();
    private Enemy enemy;
    // bool values
    private static Boolean isDebugging = false; // disables game over if true
    private static Boolean isGameOver;
    /**
     * Constructor for objects of class Level.
     */
    public Level()
    {    
        // edit the size to fit your screen
        super(1600, 800, 1); 
        GreenfootImage bg = new GreenfootImage("background.png");
        bg.scale(getWidth(), getHeight());
        setBackground(bg);
        isGameOver = false;
        Greenfoot.setSpeed(50);
        prepare();
    }

    /**
     * Prepare the world for the start of the program.
     * That is: create the initial objects and add them to the world.
     */
    private void prepare()
    {
        addObject(player,getWidth()/2,getHeight()/2);
        addObject(counter,50,20);
    }

    /** 
     * The game is over
     */
    public static void end()
    {
        if (!isDebugging)
        {
            isGameOver = true;
        }
    }

    /**
     * The act method checks score for player weapon upgrade and controls the
     * spawning of enemies.
     */
    public void act()
    {
        score = counter.getValue();
        switch(score)
        {
            case upgradeScore1:
                player.upgrade(1);
                break;
            case upgradeScore2:
                player.upgrade(2);
                break;
            case upgradeScore3:
                player.upgrade(3);
                break;
            case upgradeScore4:
                player.upgrade(4);
                break;
        }
        if (delay >= 0){
            delay--;
        }
        else if (delay <= 0)
        {
            delay = -score/delayDivisor + delayOffset;
            amount = (int)(score/amountDivisor) + 2;
            for(int i = 0; i < amount; i++)
            {
                rnd = rand.nextInt(2);
                enemy = new Enemy();
                switch(rnd){
                        //left edge
                    case 0:
                        rndSpwn = rand.nextInt(getHeight());
                        addObject(enemy,0, rndSpwn);
                        enemy.spawn();
                        break;

                        // right edge
                    case 1:
                        rndSpwn = rand.nextInt(getHeight());
                        addObject(enemy,getWidth(), rndSpwn);
                        enemy.spawn();
                        break;
                }
            }
        }
        if (isGameOver)
        {
            gameOver();
        }
    }

    /**
     * This method ends the game and stops the program.
     */
    public void gameOver()
    {
        Label label = new Label("GAME OVER", getWidth()/5);
        addObject(label,getWidth()/2,getHeight()/2);
        Greenfoot.stop();
    }
}