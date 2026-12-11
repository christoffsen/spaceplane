package game.spaceplane.physics;

public abstract class Asteroid extends Body {
    protected int type;
    protected Vector forwardDirection;
    
    public boolean isGun()
    {
        return false;
    }

    public boolean isDestroyed()
    {
        return nullified;
    }

    public void setDestroyed(boolean value)
    {
        nullified = value;
    }
    
    public int GetAsteroidType()
    {
        return type;        
    }

    /**
     * Radius of the rock art in its bitmap (circle of the same area as the
     * opaque pixels), for large, medium and small asteroids.
     */
    private static final double ART_RADIUS_L = 46;
    private static final double ART_RADIUS_M = 35;
    private static final double ART_RADIUS_S = 21;

    public double getCollisionRadius()
    {
        switch (type)
        {
            case 1: return ART_RADIUS_L * collisionScale;
            case 2: return ART_RADIUS_M * collisionScale;
            case 3: return ART_RADIUS_S * collisionScale;
        }
        return super.getCollisionRadius();
    }
    
    public boolean isShip()
    {
        return false;
    }
    
    public void setPosition(Vector position) {
    	this.position = position;
    }
    
    public Vector getPosition() {
    	return position;
    }
    
    
    public void setDirection(Vector direction) {
    	this.forwardDirection = direction;
    }
    
    public Vector getDirection() {
    	return forwardDirection;
    }
    
}
