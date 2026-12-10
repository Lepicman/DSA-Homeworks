// Repository: https://github.com/Lepicman/DSA-Homeworks

class NDArray {
    private final int[] data;
    private final int[] D; // dimensions
    private final int[] coef;
    private final int n;
    private int totalSize;

    public NDArray(int... D) {
        if (D == null || D.length == 0)
            throw new IllegalArgumentException("Empty dimensions.");
        this.n = D.length;
        this.D = new int[n];
        this.totalSize = 1;
        for (int i = 0; i < n; i++) {
            if (D[i] <= 0)
                throw new IllegalArgumentException("Invalid dimension.");
            this.D[i] = D[i];
            totalSize *= D[i];
        }

        this.data = new int[totalSize];

        /*
            When we want to save an ND array to a linear array, we use
            the offset formula to find the element index.
            For example:
                a[3][4][5] ( a[D_0][D_1][D_2] )
                offset(a[1][2][3]) = 1 * 20 + 2 * 5 + 3 * 1 = 33

            So:
                offset(a[i_0][i_1]......[i_n-1]) = i_0 * (D_1 * D_2 ... * D_n-1) +
                    i_1 * (D_2 * .... * D_n-1) + ..... + i_n-2 * (D_n-1) + i_n-1 * (1)

            We define coef[i] as the phrase in parentheses:
                coef[i] = (D_i+1 * D_i+2 * ... * D_n-1) && coef[n-1] = 1


        */

        this.coef = new int[n];
        this.coef[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--)
            this.coef[i] = this.coef[i + 1] * this.D[i + 1];

    }

    private int offset(int... I) {
        if (I == null || I.length == 0 || I.length != n)
            throw new IllegalArgumentException("Empty or not exact dimensions.");

        int offset = 0;
        for (int i = 0; i < n; i++) {
            if (I[i] < 0 || I[i] >= D[i])
                throw new IllegalArgumentException("Invalid dimension.");
            offset += I[i] * coef[i];
        }

        return offset;
    }

    public void assign(int x, int... I) {
        data[offset(I)] = x;
    }

    public int read(int... I) {
        return data[offset(I)];
    }
}


public class HW3_NDArray {
    public static void main(String[] args) {
        NDArray nd = new NDArray(3, 4, 5);
        nd.assign(100, 1, 2, 3);
        System.out.println("nd[1][2][3] = " + nd.read(1, 2, 3));
    }
}