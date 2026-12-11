package game.spaceplane.physics;

/**
 * 
 * @author Alexandra Kabak The spaceships attack. Takes in the spaceship to
 *         utilise it's position and velocity to make sure it's leaving the ship
 *         in the correct direction.
 * 
 */
public class GunAttack extends Body {

	/**
	 * Should take in Spaceship. Needs the position and vector.
	 */
	
	private static final double BULLET_SPEED = 7.5;
	private static final double MIN_FORWARD_SPEED = 2.0;

	Vector direction;
	private int owner;
	
	public GunAttack(Spaceship s) {
		direction = s.getDirection();
		mass = 5;
		position = new Vector(s.getPosition().getHead().X, s.getPosition()
				.getHead().Y);
		
		double X = s.getVelocity().getHead().X;
		double Y = s.getVelocity().getHead().Y;
		owner = s.playerNum;
		
//		double Xfactor = X / Math.abs(X);
//		double Yfactor = Y / Math.abs(Y);
		
		// Bullet leaves at BULLET_SPEED along the facing direction, plus the
		// ship's current velocity. If the ship is drifting backwards, make sure
		// the bullet still travels forward at no less than MIN_FORWARD_SPEED.
		double dirX = direction.getHead().X;
		double dirY = direction.getHead().Y;
		double vX = dirX * BULLET_SPEED + X;
		double vY = dirY * BULLET_SPEED + Y;
		double forward = vX * dirX + vY * dirY;
		if (forward < MIN_FORWARD_SPEED) {
			vX += (MIN_FORWARD_SPEED - forward) * dirX;
			vY += (MIN_FORWARD_SPEED - forward) * dirY;
		}
		velocity = new Vector(vX, vY);
		
		//velocity = new Vector(X, Y);
		
		width = 25;
		height = 25;

		name = "GunAttack";
	}

	public GunAttack(int posX, int posY){
		mass = 5;
		velocity = new Vector(0,0);
		width = 25;
		height = 25;

		name = "GunAttack";
		
		position = new Vector(posX, posY);
		direction = new Vector(0, 0);
	}

	/**
	 * Radius of the bullet art in its bitmap (circle of the same area as the
	 * opaque pixels).
	 */
	private static final double ART_RADIUS = 7.5;

	public double getCollisionRadius() {
		return ART_RADIUS * collisionScale;
	}

	public boolean isGun() {
		return true;
	}

	public boolean isDestroyed() {
		return nullified;
	}

	public void setDestroyed(boolean value) {
		nullified = value;
	}


	public Vector getDirection() {
		return direction;
	}


    public int getOwner() {
        return owner;
    }


    public void setOwner(int owner) {
        this.owner = owner;
    }
	
	


}
