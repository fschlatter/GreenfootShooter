import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Bullet here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Bullet extends Actor
{
    private int projectileSpeed;
    private int type0Speed = 30;    // Bullet
    private int type1Speed = 10;    // Flame
    private int type2Speed = 50;    // Energy
    private int projType;
    private Enemy enemy;
    private Counter counter;
    private int f;
    public Bullet()
    {
    }
    /**
     * Act - do whatever the Bullet wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public void act()
    {
        move(projectileSpeed);
        checkHit();
    }
    private void checkHit()
    {
            if (this.isAtEdge()){
                getWorld().removeObject(this);
                return;
            }
            if (isTouching(Enemy.class)){
                switch(projType){
                    case 0:
                    case 2:
                        enemy = (Enemy)getOneIntersectingObject(Enemy.class);
                        enemy.resolveHit(0);
                        getWorld().removeObject(this);
                        return;
                    case 1:
                        enemy = (Enemy)getOneIntersectingObject(Enemy.class);
                        enemy.resolveHit(1);
                        getWorld().removeObject(this);
                        return;
                }
            }
    }
    public void projectileType(int type)
    {
        projType = type;
        switch(type)
        {
            case 0:
                setImage("bullet.png");
                projectileSpeed = type0Speed;
                break;
            case 1:
                setImage("flame.png");
                projectileSpeed = type1Speed;
                break;
            case 2:
                setImage("energy.png");
                projectileSpeed = type2Speed;
                break;
        }
    }
}