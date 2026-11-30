import java.util.ArrayList;

// This class owns the grid and manages all simulation rules and entities.
public class World {
    private Entity[][] grid;
    private ArrayList<Entity> entities;
    private int currentTurn;
    
    // This constructor creates the grid and places the starting creatures and food.
    public World() {
        grid = new Entity[Settings.GRID_HEIGHT][Settings.GRID_WIDTH];
        entities = new ArrayList<Entity>();
        currentTurn = 0;

        for (int i = 0; i < Settings.STARTING_CREATURES; i++) {
            Location location = RandomFactory.randomEmptyLocation(grid);
            if (location == null) {
                break;
            }
            addEntity(new Creature(location, currentTurn));
        }
        
        for (int i = 0; i < Settings.STARTING_PREDATORS; i++) {
            Location location = RandomFactory.randomEmptyLocation(grid);
            if (location == null) {
                break;
            }
            addEntity(new Predator(location));
        }
        
        for (int i = 0; i < Settings.STARTING_HUNTERS; i++) {
            Location location = RandomFactory.randomEmptyLocation(grid);
            if (location == null) {
                break;
            }
            addEntity(new Hunter(location));
        }

        for (int i = 0; i < Settings.STARTING_FOOD; i++) {
            Location location = RandomFactory.randomEmptyLocation(grid);
            if (location == null) {
                break;
            }
            addEntity(new Food(location));
        }
    }

    // This method adds an entity when its location is inside the grid and empty.
    public void addEntity(Entity entity) {
        if (entity == null) {
            return;
        }

        int row = entity.getLocation().getRow();
        int column = entity.getLocation().getColumn();

        if (row < 0 || row >= grid.length) {
            return;
        }

        if (column < 0 || column >= grid[row].length) {
            return;
        }

        if (grid[row][column] != null) {
            return;
        }

        grid[row][column] = entity;
        entities.add(entity);
    }

    // This method removes an entity from the grid and the entity list.
    public void removeEntity(Entity entity) {
        if (entity == null) {
            return;
        }

        entity.setAlive(false);

        int row = entity.getLocation().getRow();
        int column = entity.getLocation().getColumn();

        if (row >= 0 && row < grid.length && column >= 0 && column < grid[row].length) {
            if (grid[row][column] == entity) {
                grid[row][column] = null;
            }
        }

        for (int i = 0; i < entities.size(); i++) {
            if (entities.get(i) == entity) {
                entities.remove(i);
                break;
            }
        }
    }
    
    // This method finds the food with the shortest up-down-left-right distance.
    public Location findNearestFood(Location start) {
        if (start == null) {
            return null;
        }

        Location nearestFood = null;
        int shortestDistance = 2147483647;

        for (int row = 0; row < grid.length; row++) {
            for (int column = 0; column < grid[row].length; column++) {
                Entity entity = grid[row][column];

                if (entity != null && entity.isAlive()) {
                    if (entity instanceof Food) {
                        int rowDistance = row - start.getRow();
                        int columnDistance = column - start.getColumn();

                        if (rowDistance < 0) {
                            rowDistance = -rowDistance;
                        }

                        if (columnDistance < 0) {
                            columnDistance = -columnDistance;
                        }

                        int distance = rowDistance + columnDistance;

                        if (distance < shortestDistance) {
                            shortestDistance = distance;
                            nearestFood = new Location(row, column);
                        }
                    }
                }
            }
        }

        return nearestFood;
    }

    // Finds the nearest living Creature and returns its grid location.
    public Location findNearestCreature(Location start) {
        if (start == null) {
            return null;
        }

        Location nearestCreature = null;
        int shortestDistance = 2147483647;

        for (int row = 0; row < grid.length; row++) {
            for (int column = 0; column < grid[row].length; column++) {
                Entity entity = grid[row][column];

                if (entity != null && entity.isAlive()) {
                    if (entity instanceof Creature) {
                        int rowDistance = row - start.getRow();
                        int columnDistance = column - start.getColumn();

                        if (rowDistance < 0) {
                            rowDistance = -rowDistance;
                        }

                        if (columnDistance < 0) {
                            columnDistance = -columnDistance;
                        }

                        int distance = rowDistance + columnDistance;

                        if (distance < shortestDistance) {
                            shortestDistance = distance;
                            nearestCreature = new Location(row, column);
                        }
                    }
                }
            }
        }
        return nearestCreature;
    }
    
    // Finds the nearest living Predator and returns its grid location.
    public Location findNearestPredator(Location start) {
        if (start == null) {
            return null;
        }

        Location nearestPredator = null;
        int shortestDistance = 2147483647;

        for (int row = 0; row < grid.length; row++) {
            for (int column = 0; column < grid[row].length; column++) {
                Entity entity = grid[row][column];

                if (entity != null && entity.isAlive()) {
                    if (entity instanceof Predator) {
                        int rowDistance = row - start.getRow();
                        int columnDistance = column - start.getColumn();

                        if (rowDistance < 0) {
                            rowDistance = -rowDistance;
                        }

                        if (columnDistance < 0) {
                            columnDistance = -columnDistance;
                        }

                        int distance = rowDistance + columnDistance;

                        if (distance < shortestDistance) {
                            shortestDistance = distance;
                            nearestPredator = new Location(row, column);
                        }
                    }
                }
            }
        }
        return nearestPredator;
    }
    
    // Handles combat between a Hunter and Predator by applying damage and removing defeated entities.
    private void resolveCombat(Hunter hunter, Predator predator) {
    	predator.takeDamage(Settings.HUNTER_DAMAGE);
    	
    	if (predator.getCurrentHealth() <=0) {
    		removeEntity(predator);
    		return;
    	}
    	hunter.takeDamage(Settings.PREDATOR_DAMAGE);
    	
    	if (hunter.getCurrentHealth() <=0) {
    		removeEntity(hunter);
    		return;
    	}

    }
    
    // Checks the four adjacent cells and returns a neighboring Creature if one exists.
    public Creature findAdjacentCreature(Creature creature) {
    	
    	if(creature != null && creature.isAlive()) {
    		
        	int height = getHeight();
        	int width = getWidth();
    		
            int row = creature.getLocation().getRow();
            int column = creature.getLocation().getColumn();  
            
            if (row > 0) {
            	Entity neighborAbove = grid[row - 1][column];
            	if (neighborAbove instanceof Creature) {
            		return (Creature) neighborAbove;
            	}
            }
            
            if (row < height - 1) {
                Entity neighborBelow = grid[row + 1][column];
                if (neighborBelow instanceof Creature) {
                	return (Creature) neighborBelow;
                }
            }
            
            if (column > 0) {
                Entity neighborLeft = grid[row][column - 1];
                if (neighborLeft instanceof Creature) {
                	return (Creature) neighborLeft;
                }
            }
            
            if (column < width - 1) {
                Entity neighborRight = grid[row][column + 1];
                if (neighborRight instanceof Creature) {
                	return (Creature) neighborRight;
                }
            }
            
    	}
    	return null;
    }
    
    // Checks the four adjacent cells and returns an empty Location for Creature reproduction.
    public Location findEmptyAdjacentLocation(Creature creature) {

    	    	
    	if(creature != null && creature.isAlive()) {
    		
        	int height = getHeight();
        	int width = getWidth();
    		
            int row = creature.getLocation().getRow();
            int column = creature.getLocation().getColumn();  
            
            if (row > 0) {
            	Entity above = grid[row - 1][column];
            	if (above == null) {
            		return new Location(row - 1, column);
            	}
            }
            
            if (row < height - 1) {
            	Entity below = grid[row + 1][column];
                if (below == null) {
                	return new Location(row + 1, column);
                }
            }
            
            if (column > 0) {
            	Entity left = grid[row][column - 1];
                if (left == null) {
                	return new Location(row, column - 1);
                }
            }
            
            if (column < width - 1) {
            	Entity right = grid[row][column + 1];
                if (right == null) {
                	return new Location(row, column + 1);
                }   
            }
    	}
    	return null;
    }
    
    // This method moves an entity one cell and returns true if it eats food.
    public boolean moveEntity(Entity entity, Location nextLocation) {
        if (entity == null || nextLocation == null) {
            return false;
        }

        int nextRow = nextLocation.getRow();
        int nextColumn = nextLocation.getColumn();

        if (nextRow < 0 || nextRow >= grid.length) {
            return false;
        }

        if (nextColumn < 0 || nextColumn >= grid[nextRow].length) {
            return false;
        }

        Entity occupant = grid[nextRow][nextColumn];
        boolean ateSomething = false;

        if (occupant != null) {
            if (occupant instanceof Food) {
                removeEntity(occupant);
                ateSomething = true;
            } else if (entity instanceof Predator && occupant instanceof Creature){
            	removeEntity(occupant);
            	ateSomething = true;
            } else if (entity instanceof Hunter && occupant instanceof Predator){
            	//casting to allow passing into resolveCombat
            	resolveCombat((Hunter) entity, (Predator) occupant);
            	return entity.isAlive();
            } else {
                return false;
            }
        }

        Location oldLocation = entity.getLocation();
        grid[oldLocation.getRow()][oldLocation.getColumn()] = null;

        entity.setLocation(nextLocation);
        grid[nextRow][nextColumn] = entity;

        return ateSomething;
    }

    // This method runs one turn for each entity, then gives empty cells a chance to grow food.
    public void takeTurn() {
    	currentTurn ++;
        ArrayList<Entity> turnOrder = new ArrayList<Entity>();

        // Make a list of the entities that should act during this turn.
        for (int i = 0; i < entities.size(); i++) {
            turnOrder.add(entities.get(i));
        }

        for (int i = 0; i < turnOrder.size(); i++) {
            Entity entity = turnOrder.get(i);

            if (entity != null && entity.isAlive()) {
                entity.takeTurn(this);
            }
        }

        respawnFood();
    }

    // Method used to track turns
    public int getCurrentTurn() {
        return currentTurn;
    }
    
    // This method checks each empty cell for a chance to receive new food.
    public void respawnFood() {
        for (int row = 0; row < grid.length; row++) {
            for (int column = 0; column < grid[row].length; column++) {
                if (grid[row][column] == null) {
                    if (RandomFactory.shouldRespawn(Settings.FOOD_RESPAWN_PERCENT)) {
                        addEntity(new Food(new Location(row, column)));
                    }
                }
            }
        }
    }

    // This method returns the grid so the view can draw its current contents.
    public Entity[][] getGrid() {
        return grid;
    }

    // This method returns the grid height.
    public int getHeight() {
        return grid.length;
    }

    // This method returns the grid width.
    public int getWidth() {
        return grid[0].length;
    }

    // This method returns a text version of the grid for the model driver.
    public String getGridText() {
        String result = "";

        for (int row = 0; row < grid.length; row++) {
            for (int column = 0; column < grid[row].length; column++) {
                if (grid[row][column] == null) {
                    result = result + ". ";
                } else {
                    result = result + grid[row][column].getSymbol() + " ";
                }
            }
            result = result + "\n";
        }

        return result;
    }
}