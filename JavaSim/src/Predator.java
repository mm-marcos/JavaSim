
public class Predator extends Entity {
	private int maxHealth = 100;
	private int currentHealth = maxHealth;
	
	public Predator(Location location) {
        super(location);
    }
	
    @Override
    public char getSymbol() {
        return 'P';
    }
    
    // Tracks the Predator's current health.
    public int getCurrentHealth() {
    	return currentHealth;
    }
    
    // Controls the Predator's behavior during each simulation turn. Predators chase creatures.
    @Override 
    public void takeTurn(World world){
        Location creatureLocation = world.findNearestCreature(getLocation());
        
        if (creatureLocation != null) {
            int nextRow = getLocation().getRow();
            int nextColumn = getLocation().getColumn();

            // Move vertically first. If already in the same row, move horizontally.
            if (creatureLocation.getRow() < nextRow) {
                nextRow = nextRow - 1;
            } else if (creatureLocation.getRow() > nextRow) {
                nextRow = nextRow + 1;
            } else if (creatureLocation.getColumn() < nextColumn) {
                nextColumn = nextColumn - 1;
            } else if (creatureLocation.getColumn() > nextColumn) {
                nextColumn = nextColumn + 1;
            }

            Location nextLocation = new Location(nextRow, nextColumn);
            world.moveEntity(this, nextLocation);
        }

    }
    
    // Reduces the Predator's health when it takes damage.
    public void takeDamage(int damage) {
    	if (currentHealth > 0) {
    		currentHealth -= damage;
    		markDamaged(); 
    	}
    	if(currentHealth < 0) {
    		currentHealth = 0;
    	}
    }
}
