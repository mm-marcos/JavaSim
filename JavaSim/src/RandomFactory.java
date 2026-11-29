import java.util.Random;

// This factory creates random locations and makes random respawn decisions.
public class RandomFactory {
    private static Random random = new Random();

    // This method returns a random empty location, or null if the grid is full.
    public static Location randomEmptyLocation(Entity[][] grid) {
        int emptyCount = 0;

        for (int row = 0; row < grid.length; row++) {
            for (int col = 0; col < grid[row].length; col++) {
                if (grid[row][col] == null) {
                    emptyCount ++;
                }
            }
        }

        if (emptyCount == 0) {
            return null;
        }
        
        int chosen = random.nextInt(emptyCount);
        int current = 0;

        for (int row = 0; row < grid.length; row++) {
            for (int col = 0; col < grid[row].length; col++) {
                if (grid[row][col] == null) {
                    if (current == chosen) {
                        return new Location(row, col);
                    }
                    current ++;
                }
            }
        }

        return null;
    }

    // This method returns true when a random percentage check succeeds.
    public static boolean shouldRespawn(int percent) {
        
    	if (percent <= 0) return false;
        if (percent >= 100) return true;
        
        int number = random.nextInt(100);

        return (number < percent);
    }
}