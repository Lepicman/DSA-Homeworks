// Repository: https://github.com/Lepicman/DSA-Homeworks

public class HW2_LaplaceDeterminant {
    public static double determinate(double[][] a) {
        int n = a.length;
        for (double[] row : a)
            if (row.length != n)
                throw new IllegalArgumentException("The matrix must be square.");

        if (n == 1)
            return a[0][0];
        if (n == 2)
            return a[0][0] * a[1][1] - a[0][1] * a[1][0];

        double det = 0;

        // Along the first column.
        for (int i = 0; i < n; i++) {
            int sign = (i % 2 == 0) ? 1 : -1;
            det += a[i][0] * sign * determinate(subMatrix(a, i, 0));
        }

        return det;
    }

    public static double[][] subMatrix(double[][] a, int row, int col) {
        int n = a.length;
        double[][] b = new double[n - 1][n - 1];
        int x = 0;
        for (int i = 0; i < n; i++) {
            if (i == row)
                continue;
            int y = 0;
            for (int j = 0; j < n; j++) {
                if (j == col)
                    continue;
                b[x][y] = a[i][j];
                y++;
            }
            x++;
        }

        return b;
    }

    public static void main(String[] args) {
        double[][] a = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };
        double[][] b = {
                {2, 1, 0, 3},
                {1, 0, 2, 1},
                {3, 2, 1, 0},
                {0, 1, 1, 2}
        };

        System.out.println("Determinate: " + determinate(a) + ", " + determinate(b)); // 0, -28
    }
}

/* ---------------------------- Complexity ----------------------------
    The time complexity is O(n!), because for each matrix of size k, we create
    k submatrices of size k-1 and recursively call the determinant function
    for each of them.
*/