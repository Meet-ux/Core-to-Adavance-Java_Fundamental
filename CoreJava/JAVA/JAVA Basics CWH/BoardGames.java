import java.util.*;

public class BoardGames {

    static class Cell {
        int x, y, steps;

        Cell(int x, int y, int steps) {
            this.x = x;
            this.y = y;
            this.steps = steps;
        }
    }

    public static int minMoves(int[][] grid, int[] src, int[] dest, int[] move) {
        int m = grid.length;
        int n = grid[0].length;

        boolean[][] visited = new boolean[m][n];

        int dx = move[0];
        int dy = move[1];

        // Four directional moves based on move rule
        // forward, right (rotate 90 clockwise), left (rotate 90 anticlockwise), back (rotate 180)
        int[][] directions = {
            {dx, dy},       // forward
            {dy, -dx},      // right
            {-dy, dx},      // left
            {-dx, -dy}      // back
        };

        Queue<Cell> queue = new LinkedList<>();
        queue.add(new Cell(src[0], src[1], 0));
        visited[src[0]][src[1]] = true;

        while (!queue.isEmpty()) {
            Cell curr = queue.poll();

            if (curr.x == dest[0] && curr.y == dest[1]) {
                return curr.steps;
            }

            for (int[] dir : directions) {
                int nx = curr.x + dir[0];
                int ny = curr.y + dir[1];

                if (nx >= 0 && ny >= 0 && nx < m && ny < n &&
                    !visited[nx][ny] && grid[nx][ny] == 0) {
                    visited[nx][ny] = true;
                    queue.add(new Cell(nx, ny, curr.steps + 1));
                }
            }
        }

        return -1; // destination not reachable
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int m = sc.nextInt();
        int n = sc.nextInt();
        int[][] grid = new int[m][n];

        for (int i = 0; i < m; i++)
            for (int j = 0; j < n; j++)
                grid[i][j] = sc.nextInt();

        int[] src = {sc.nextInt(), sc.nextInt()};
        int[] dest = {sc.nextInt(), sc.nextInt()};
        int[] move = {sc.nextInt(), sc.nextInt()};

        int result = minMoves(grid, src, dest, move);
        System.out.println(result);
    }
}
