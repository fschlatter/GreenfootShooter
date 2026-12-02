import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Enemy here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Enemy extends Actor
{
    private int moveSpeed = 5;
    private int delay;
    private int timeOnFire = 40;

    private Boolean isOnFire = false;

    private Player player;
    private World world;
    private Counter counter;
    /** 
     * This is the constructor of the enemy, it resizes the image
     */
    public Enemy()
    {
        GreenfootImage image = getImage();
        image.scale(image.getWidth()/2, image.getHeight()/2);
        setImage(image);
    }

    /**
     * Act - do whatever the Enemy wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public void act()
    {
        turnTowards(player.getX(), player.getY());
        move(moveSpeed);
        checkTouching();
        if (isOnFire)
        {
            burning();
        }
    }

    private void burning()
    {
        if(delay > 0)
        {
            delay--;
        }
        else
        {
            counter.add(1);
            getWorld().removeObject(this);
            return;
        }
    }

    /**
     * This method gets the currently spawned instance of the player once the
     * enemy spawns
     */
    public void spawn()
    {
        player = getWorld().getObjects(Player.class).get(0);
        world = getWorld();
        counter = getWorld().getObjects(Counter.class).get(0);
    }

    /**
     * This method checks if the enemy is touching the player
     */
    private void checkTouching()
    {
        if (isTouching(Player.class))
        {
            Level.end();
            getWorld().removeObject(this);
        }
    }

    public void resolveHit(int type)
    {
        switch(type) 
        {
            case 0:
                counter.add(1);
                getWorld().removeObject(this);
                return;
            case 1:
                if(!isOnFire)
                {
                    delay = timeOnFire; 
                    isOnFire= true;
                    setImage("enemyFire.png");
                    GreenfootImage image = getImage();
                    image.scale(image.getWidth()/2, image.getHeight()/2);
                    setImage(image);
                }
                else
                {
                    delay-= 3;
                }
        }
    }
}