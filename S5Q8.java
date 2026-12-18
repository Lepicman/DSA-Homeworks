// Repository: https://github.com/Lepicman/DSA-Homeworks

import java.util.*;

public class S5Q8 {
    static class Cell {
        int x, y, d; // direction
        public Cell(int x, int y, int d) {
            this.x = x;
            this.y = y;
            this.d = d;
        }
    }

    private static final int[] DX = {-1, -1, -1, 0, 0, 1, 1, 1};
    private static final int[] DY = {-1, 0, 1, -1, 1, -1, 0, 1};

    public static void solve(int[][] maze) {
        int n = maze.length;
        boolean[][] visited = new boolean[n][n];
        Stack<Cell> s = new Stack<>();
        s.push(new Cell(0, 0, 0));
        visited[0][0] = true;
        while (!s.isEmpty()) {
            Cell c = s.peek();
            if (c.x == n - 1 && c.y == n - 1) {
                printPath(s, maze);
                return;
            }

            boolean moved = false;
            while (c.d < 8) {
                int newX = c.x + DX[c.d];
                int newY = c.y + DY[c.d];
                c.d++;

                if (0 <= newX && newX < n && 0 <= newY && newY < n
                    && maze[newX][newY] == 0 && ! visited[newX][newY]) {
                    visited[newX][newY] = true;
                    s.push(new Cell(newX, newY, 0));
                    moved = true;
                    break;
                }
            }
            if (!moved)
                s.pop();
        }

        System.out.println("No path found.");
    }

    private static void printPath(Stack<Cell> s, int[][] maze) {
        Stack<Cell> revS = new Stack<>();
        while (!s.isEmpty())
            revS.push(s.pop());
        while (!revS.isEmpty()) {
            Cell c = revS.pop();
            System.out.println("(x, y) = (" + c.x + ", " + c.y + ") - (d: " + (c.d - 1) + ")\n");
        }
    }

    public static void main(String[] args) {
        int[][] maze = {
                {0, 0, 1, 1, 1, 1, 0},
                {1, 1, 0, 1, 0, 0, 1},
                {0, 0, 0, 1, 0, 1, 0},
                {0, 1, 1, 1, 0, 0, 0},
                {0, 0, 0, 0, 1, 1, 0},
                {1, 1, 1, 1, 1, 1, 0},
                {1, 1, 1, 0, 0, 0, 0}
        };

        System.out.println("d: 0   1   2   3   4   5   6   7");
        System.out.println("   NW  N   NE  W   E   SW  S   SE");
        solve(maze);
    }
}
