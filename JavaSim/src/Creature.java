// This class represents a creature that searches for food and can starve.
public class Creature extends Entity {
    private int turnsWithoutFood;
    private int lastReproductionTurn;

    // This constructor creates a creature at the given location.
    public Creature(Location location, int currentTurn) {
        super(location);
        turnsWithoutFood = 0;
        lastReproductionTurn = currentTurn;
    }

    // This method returns C so the grid can display a creature.
    @Override
    public char getSymbol() {
        return 'C';
    }

    // This method moves the creature toward its nearest food, checks for starvation, and reproduction conditions.
    @Override
    public void takeTurn(World world) {
        if (!isAlive()) {
            return;
        }

        boolean ateFood = false;
        Location foodLocation = world.findNearestFood(getLocation());
        Creature adjacentCreature = world.findAdjacentCreature(this);
        
        if (adjacentCreature != null && adjacentCreature.canReproduce(world) && this.canReproduce(world)) {
        	Location offspringLocation = world.findEmptyAdjacentLocation(this);

        	    if (offspringLocation == null) { 
        	    	offspringLocation = world.findEmptyAdjacentLocation(adjacentCreature);
        	    }
        	    
        	    if (offspringLocation != null) {
        	    	world.addEntity(new Creature(offspringLocation, world.getCurrentTurn()));
        	    	resetReproductionCooldown(world);
        	    	adjacentCreature.resetReproductionCooldown(world);
        	    }
        	}

        if (foodLocation != null) {
            int nextRow = getLocation().getRow();
            int nextColumn = getLocation().getColumn();

            // Move vertically first. If already in the same row, move horizontally.
            if (foodLocation.getRow() < nextRow) {
                nextRow = nextRow - 1;
            } else if (foodLocation.getRow() > nextRow) {
                nextRow = nextRow + 1;
            } else if (foodLocation.getColumn() < nextColumn) {
                nextColumn = nextColumn - 1;
            } else if (foodLocation.getColumn() > nextColumn) {
                nextColumn = nextColumn + 1;
            }

            Location nextLocation = new Location(nextRow, nextColumn);
            ateFood = world.moveEntity(this, nextLocation);
        }

        if (ateFood) {
            turnsWithoutFood = 0;
        } else {
            turnsWithoutFood = turnsWithoutFood + 1;
        }

        if (turnsWithoutFood >= Settings.STARVATION_TURNS) {
            world.removeEntity(this);
        }
    }
    
    // Checks whether the Creature is alive and has waited long enough to reproduce again.
    public boolean canReproduce(World world) {
    	if (isAlive()) {
    		int thisTurn = world.getCurrentTurn();
    		if (thisTurn - lastReproductionTurn >= Settings.REPRODUCTION_COOLDOWN) {
    			return true;
    		}
    	}
    	return false;
    }
    
    // Resets the Creature's reproduction cooldown by recording the current simulation turn.
    public void resetReproductionCooldown(World world) {
        lastReproductionTurn = world.getCurrentTurn();
    }
}