import java.util.*;

public class CatPathfinding {

    static class PathNode implements Comparable<PathNode> {
        int row, col;
        int g, h, f;
        PathNode parent;

        public PathNode(int row, int col) {
            this.row = row;
            this.col = col;
        }

        public void calculateF() {
            f = g + h;
        }

        @Override
        public int compareTo(PathNode other) {
            return Integer.compare(this.f, other.f);
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (!(obj instanceof PathNode)) return false;
            PathNode other = (PathNode) obj;
            return row == other.row && col == other.col;
        }

        @Override
        public int hashCode() {
            return Objects.hash(row, col);
        }
    }

    private static final int[][] DIRECTIONS = {
            {-1, 0}, {0, -1}, {0, 1}, {1, 0}
    };

    private static int heuristic(PathNode current, PathNode target) {
        return Math.abs(current.row - target.row) + Math.abs(current.col - target.col);
    }

    private static boolean isValidPosition(int row, int col, javax.swing.JPanel[][] panels) {
        if (row < 0 || col < 0 || row >= 12 || col >= 12) {
            return false;
        }
        return !panels[row][col].getBackground().equals(java.awt.Color.BLACK);
    }

    public static int[] findClosestMouse(int catRow, int catCol, List<int[]> micePositions) {
        if (micePositions.isEmpty()) return null;

        int[] closest = micePositions.get(0);
        int minDist = Math.abs(catRow - closest[0]) + Math.abs(catCol - closest[1]);

        for (int[] mouse : micePositions) {
            int dist = Math.abs(catRow - mouse[0]) + Math.abs(catCol - mouse[1]);
            if (dist < minDist) {
                minDist = dist;
                closest = mouse;
            }
        }
        return closest;
    }

    public static List<PathNode> findPath(int startRow, int startCol, int goalRow, int goalCol,
                                          javax.swing.JPanel[][] panels) {

        PathNode start = new PathNode(startRow, startCol);
        PathNode goal = new PathNode(goalRow, goalCol);

        PriorityQueue<PathNode> openSet = new PriorityQueue<>();
        Set<PathNode> closedSet = new HashSet<>();

        start.g = 0;
        start.h = heuristic(start, goal);
        start.calculateF();
        openSet.add(start);

        while (!openSet.isEmpty()) {
            PathNode current = openSet.poll();

            if (current.equals(goal)) {
                return reconstructPath(current);
            }

            closedSet.add(current);

            for (int[] dir : DIRECTIONS) {
                int newRow = current.row + dir[0];
                int newCol = current.col + dir[1];

                if (!isValidPosition(newRow, newCol, panels)) continue;

                PathNode neighbor = new PathNode(newRow, newCol);
                if (closedSet.contains(neighbor)) continue;

                int tentativeG = current.g + 1;

                PathNode existingNeighbor = findInQueue(openSet, neighbor);
                if (existingNeighbor == null) {
                    neighbor.g = tentativeG;
                    neighbor.h = heuristic(neighbor, goal);
                    neighbor.calculateF();
                    neighbor.parent = current;
                    openSet.add(neighbor);
                } else if (tentativeG < existingNeighbor.g) {
                    openSet.remove(existingNeighbor);
                    existingNeighbor.g = tentativeG;
                    existingNeighbor.calculateF();
                    existingNeighbor.parent = current;
                    openSet.add(existingNeighbor);
                }
            }
        }

        return null;
    }

    private static PathNode findInQueue(PriorityQueue<PathNode> queue, PathNode target) {
        for (PathNode node : queue) {
            if (node.equals(target)) return node;
        }
        return null;
    }

    private static List<PathNode> reconstructPath(PathNode current) {
        List<PathNode> path = new ArrayList<>();
        while (current != null) {
            path.add(current);
            current = current.parent;
        }
        Collections.reverse(path);
        return path;
    }

    public static int getNextDirection(int catRow, int catCol, int targetRow, int targetCol,
                                       javax.swing.JPanel[][] panels) {

        List<PathNode> path = findPath(catRow, catCol, targetRow, targetCol, panels);

        if (path == null || path.size() < 2) {
            return 3;
        }

        PathNode nextStep = path.get(1);

        int rowDiff = nextStep.row - catRow;
        int colDiff = nextStep.col - catCol;

        if (rowDiff == -1) return 1;
        if (colDiff == -1) return 2;
        if (colDiff == 1) return 3;
        if (rowDiff == 1) return 4;

        return 3;
    }

    public static boolean checkCollision(int catRow, int catCol, List<int[]> micePositions) {
        for (int[] mouse : micePositions) {
            if (mouse[0] == catRow && mouse[1] == catCol) {
                return true;
            }
        }
        return false;
    }
}