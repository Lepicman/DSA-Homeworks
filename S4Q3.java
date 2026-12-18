class TwoQueues {
    private final int SIZE = 100;
    private int[] a = new int[SIZE];

    // First queue
    private int r1 = -1, f1 = 0, n1 = 0;
    // Second queue
    private int r2 = SIZE, f2 = SIZE - 1, n2 = 0;
    // f1 ...... r1 ... r2 ...... f2

    public boolean isFull() {
        return n1 + n2 == 100;
    }
    public boolean isEmpty1() {
        return n1 == 0;
    }
    public boolean isEmpty2() {
        return n2 == 0;
    }

    // Shifting first queue to end left
    private void shift1() {
        for (int i = 0; i < n1; i++)
            a[i] = a[f1 + i];
        f1 = 0;
        r1 = n1 - 1;
    }

    // Shifting second queue to end right
    private void shift2() {
        for (int i = 0; i < n2; i++)
            a[SIZE - 1 - i] = a[f2 - i];
        f2 = SIZE - 1;
        r2 = SIZE - n2;
    }

    public void enQueue1(int x) {
        if (this.isFull())
            throw new FullQueueException("Queue is full");

        if (r1 + 1 == r2) {
            if (f1 != 0)
                shift1();
            if (r1 + 1 == r2)
                shift2();
        }
        r1++;
        a[r1] = x;
        n1++;
    }

    public void enQueue2(int x) {
        if (this.isFull())
            throw new FullQueueException("Queue is full");

        if (r2 - 1 == r1) {
            if (f2 != SIZE - 1)
                shift2();
            if (r2 - 1 == r1)
                shift1();
        }
        r2--;
        a[r2] = x;
        n2++;
    }

    public int deQueue1() {
        if (this.isEmpty1())
            throw new EmptyQueueException("Queue is empty");

        int value = a[f1];
        n1--;
        if (n1 == 0) {
            r1 = -1;
            f1 = 0;
        }
        else
            f1++;
        return value;
    }

    public int deQueue2() {
        if (this.isEmpty2())
            throw new EmptyQueueException("Queue is empty");

        int value = a[f2];
        n2--;
        if (n2 == 0) {
            r2 = SIZE;
            f2 = SIZE - 1;
        }
        else
            f2--;
        return value;
    }
}


public class S4Q3 {
    public static void main(String args[]) {
        TwoQueues tq = new TwoQueues();
        for (int i = 1; i <= 70; i++) // 70:0
            tq.enQueue1(i);
        for (int i = 1; i <= 20; i++) // 70:20
            tq.enQueue2(i);
        for (int i = 1; i <= 20; i++) // 50:20
            tq.deQueue1();
        for (int i = 1; i <= 20; i++) // 50:40
            tq.enQueue2(i);
        while (!tq.isEmpty1())
            System.out.print(tq.deQueue1() + " ");
        System.out.println();
        while (!tq.isEmpty2())
            System.out.print(tq.deQueue2() + " ");
        System.out.println();
        // Result must be: 21, ..., 70 && 1, ... , 20, 1, ... , 20
    }
}
