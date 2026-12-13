import processing.core.PImage;

import java.util.List;
import java.util.Random;

public class Cat extends ActiveAnimatedEntity {
    public static final String CAT_KEY = "cat";
    public static final int CAT_ACTION_PERIOD = 0;
    public static final int CAT_ANIMATION_PERIOD = 1;
    public static final int CAT_LIMIT = 2;
    public static final int CAT_NUM_PROPERTIES = 3;
    public Random rand = new Random();

    public Cat(String id, Point position, List<PImage> images, double actionPeriod,
                double animationPeriod) {
        super(id, position, images, actionPeriod, animationPeriod);
    }
    /**
     * Dudes can move to any unoccupied point or points occupied by stumps.
     */
    @Override
    public void executeActivity(WorldModel world, ImageStore imageStore, EventScheduler scheduler) {
        poop(world,imageStore);
        moveTo(world, scheduler);
        scheduler.scheduleEvent(this, new Activity(this, world, imageStore), this.getActionPeriod());
        String key = "poop";
        List<PImage> imgs = imageStore.getImageList(key);

        for (PImage img : imgs) {
            img.resize(VirtualWorld.TILE_WIDTH, VirtualWorld.TILE_HEIGHT);
        }
    }
    /**
     * The default movement of the Dude assumes we haven't yet reached the target.
     * Each subclass will specify behaviours for when we reach the target.
     */
    public void poop(WorldModel world, ImageStore images)
    {
        Background poop = new Background(("poop" + System.currentTimeMillis()), images.getImageList("poop"));

        world.setBackgroundCell(getPosition(), poop);
    }
    public void moveTo(WorldModel world, EventScheduler scheduler) {
        int x = rand.nextInt(3)-1;
        int y = rand.nextInt(3)-1;
        Point nextPos = new Point(getPosition().x +x, getPosition().y +y);
        if(!world.isOccupied(nextPos) && world.withinBounds(nextPos))
        {
            world.moveEntity(scheduler, this, nextPos);
        }
    }
}
