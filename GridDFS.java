import java.util.*;

public class GridDFS {
    static final int ROW = 3;
    static final int COL = 3;

    // Direction vectors for up, down, left, right
    static final int[] dRow = {0, 1, 0, -1};
    static final int[] dCol = {-1, 0, 1, 0};

    // Check if cell is inside grid and not visited
    static boolean isValid(int row, int col, boolean[][] visited) {
        return (row >= 0 && col >= 0 && row < ROW && col < COL && !visited[row][col]);
    }

    // DFS traversal on grid using stack to avoid recursion
    static void DFS(int startRow, int startCol, int[][] grid) {
        boolean[][] visited = new boolean[ROW][COL];
        Deque<int[]> stack = new ArrayDeque<>();
        stack.push(new int[]{startRow, startCol});

        while (!stack.isEmpty()) {
            int[] curr = stack.pop();
            int row = curr[0];
            int col = curr[1];

            if (!isValid(row, col, visited)) continue;

            visited[row][col] = true;
            System.out.print(grid[row][col] + " ");

            // Check adjacent cells (left, down, right, up)
            for (int i = 0; i < 4; i++) {
                int adjRow = row + dRow[i];
                int adjCol = col + dCol[i];
                if (isValid(adjRow, adjCol, visited)) {
                    stack.push(new int[]{adjRow, adjCol});
                }
            }
        }
    }

    public static void main(String[] args) {
        int[][] grid = {
            {-1, 2, 3},
            {0, 9, 8},
            {1, 0, 1}
        };
        System.out.println("DFS traversal starting at (0, 0):");
        DFS(0, 0, grid);
    }
}
