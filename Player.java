import greenfoot.*; // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
import java.util.Random;
import greenfoot.GreenfootSound;

/**
 * Write a description of class Player here.
 * 
 * @author Fabian Schlatter 
 * @version 15.12.2023
 */
public class Player extends Actor
{
    private int upgradeLevel;
    private int energyTimer;
    private final class pistol
    {
        protected static final int cooldownTime = 15;
        protected static final int bulletSpread = 5;
        protected static final String img = "main character.png";
    }
    private final class machinegun
    {
        protected static final int cooldownTime = 5;
        protected static final int bulletSpread = 15;
        protected static final String img = "main character1.png";
    }
    private final class flamethrower
    {
        protected static final int cooldownTime = 0;
        protected static final int bulletSpread = 30;
        protected static final String img = "main character2.png";
    }
    private final class energyorb
    {
        protected static final int cooldownTime = 0;
        protected static final int bulletSpread = 0;
        protected static final String img = "main character3.png";
    }
    private final class minigun
    {
        protected static final int cooldownTime = 1;
        protected static final int bulletSpread = 10;
        protected static final String img = "main character4.png";
    }
    private int cooldown;
    private int cooldownTime;
    private int bulletSpread;
    Random rand = new Random();
    /**
     * Constructor for objects of class Player.
     */
    public Player()
    {
        upgrade(0);
    }

    /**
     * Act - do whatever the Player wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public void act()
    {
        turnToMouse();
        move();
        if (upgradeLevel == 3){
            if (energyTimer != 0){
                energyTimer--;
            }
            else{
                energyTimer = 89;
            }
        }
        if (cooldown != 0){
            cooldown--;
        }
        else { 
            shoot();
            cooldown = cooldownTime; 
        }
    }

    /**
     * This method makes the player rotate towards the mouse
     */
    private void turnToMouse()
    {
        MouseInfo mi = Greenfoot.getMouseInfo();
        if (mi != null) 
        {
            turnTowards(mi.getX(), mi.getY());
        }
    }
    private int walkSpeed = 7;
    /**
     * This method moves the player with the movement keys (WASD, arrows)
     */
    private void move()
    {
        // go up
        if (Greenfoot.isKeyDown("W") || Greenfoot.isKeyDown("up")) setLocation(getX(), getY() - walkSpeed);
        // go down
        if (Greenfoot.isKeyDown("S") || Greenfoot.isKeyDown("down")) setLocation(getX(), getY() + walkSpeed);
        // go left
        if (Greenfoot.isKeyDown("A") || Greenfoot.isKeyDown("left")) setLocation(getX() - walkSpeed, getY());
        // go right
        if (Greenfoot.isKeyDown("D") || Greenfoot.isKeyDown("right")) setLocation(getX() + walkSpeed, getY());
    }

    /**
     * This method spawns the projectiles
     */
    private void shoot()
    {
        Bullet bullet;
        Bullet energy;
        int bulletRot;
        switch(upgradeLevel){
            case 0: // pistol
                bulletRot = rand.nextInt(bulletSpread) + this.getRotation() - bulletSpread/2;
                bullet = new Bullet();
                getWorld().addObject(bullet,getX(),getY());
                bullet.setRotation(this.getRotation());
                bullet.move(70);
                bullet.setRotation(bulletRot);
                bullet.projectileType(0);
                break;
            case 1: // machinegun
                bulletRot = rand.nextInt(bulletSpread) + this.getRotation() - bulletSpread/2;
                bullet = new Bullet();
                getWorld().addObject(bullet,getX(),getY());
                bullet.setRotation(this.getRotation());
                bullet.move(85);
                bullet.setRotation(bulletRot);
                bullet.projectileType(0);
                break;
            case 2: // flamethrower
                Bullet flame = new Bullet();
                int flameRot = rand.nextInt(bulletSpread) + this.getRotation() - bulletSpread/2;
                getWorld().addObject(flame,getX(),getY());
                flame.setRotation(this.getRotation());
                flame.move(85);
                flame.setRotation(flameRot);
                flame.projectileType(1);
                break;
            case 3: // energy orb
                int energyRot = this.getRotation();
                for(int i = 0; i < 4; i++)
                {
                    energy = new Bullet();
                    getWorld().addObject(energy,getX(),getY());
                    energy.setRotation(this.getRotation());
                    energy.move(37);
                    energy.setRotation(energyRot+energyTimer+90*i);
                    energy.projectileType(2);
                }
                break;
            case 4: //minigun
                bulletRot = rand.nextInt(bulletSpread) + this.getRotation() - bulletSpread/2;
                bullet = new Bullet();
                getWorld().addObject(bullet,getX(),getY());
                bullet.setRotation(this.getRotation());
                bullet.move(93);
                bullet.setRotation(bulletRot);
                bullet.projectileType(0);
                break;
        }
    }

    /**
     * This method gives the player a stronger weapon
     */
    public void upgrade(int level)
    {
        upgradeLevel = level;
        GreenfootImage image;
        switch(level){
            case 0:
                changeImage(pistol.img);
                cooldownTime = pistol.cooldownTime;
                bulletSpread = pistol.bulletSpread;
                break;
            case 1:
                changeImage(machinegun.img);
                cooldownTime = machinegun.cooldownTime;
                bulletSpread = machinegun.bulletSpread;
                break;
            case 2:
                changeImage(flamethrower.img);
                cooldownTime = flamethrower.cooldownTime;
                bulletSpread = flamethrower.bulletSpread;
                break;
            case 3:
                changeImage(energyorb.img);
                cooldownTime = energyorb.cooldownTime;
                bulletSpread = energyorb.bulletSpread;
                break;
            case 4:
                changeImage(minigun.img);
                cooldownTime = minigun.cooldownTime;
                bulletSpread = minigun.bulletSpread;
                break;
        }
    }

    /**
     * This method sizes the player image to proper dimensions 
     */
    private void changeImage(String img)
    {
        GreenfootImage image;
        setImage(img);
        image = getImage();
        image.scale(image.getWidth()/2, image.getHeight()/2);
        setImage(image);
    }
}