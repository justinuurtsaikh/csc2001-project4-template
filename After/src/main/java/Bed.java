import processing.core.PImage;

import java.util.List;

public class Bed extends ActiveAnimatedEntity {
    public static final double CAT_ACTION_PERIOD = 2.0;
    public static final double ANIMATION_PERIOD = 2.0;
    public Bed(String id, Point p, List<PImage> images){
        super(id,p,images,2.0,1000.0);
    }

    @Override
    public void executeActivity(WorldModel world, ImageStore imageStore, EventScheduler scheduler) {
        Point p = getPosition();
        world.removeEntity(scheduler,this);
        Cat cat = new Cat("cat"+System.currentTimeMillis(), p, imageStore.getImageList("cat"),2,2);
        String key = "cat";
        List<PImage> imgs = imageStore.getImageList(key);

        for (PImage img : imgs) {
            img.resize(VirtualWorld.TILE_WIDTH, VirtualWorld.TILE_HEIGHT);
        }
        world.addEntity(cat);
        cat.scheduleActions(scheduler,world,imageStore);
    }
}

