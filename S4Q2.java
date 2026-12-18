class FullQueueException extends RuntimeException {
    public FullQueueException(String msg) {
        super(msg);
    }
}

class EmptyQueueException extends RuntimeException {
    public EmptyQueueException(String msg) {
        super(msg);
    }
}

// The queue is ascending. To make it descending, only deQueue changes.
class PriorityQueue {
    private int[] a;
    private int size;
    private int n;

    public PriorityQueue(int size) {
        this.size = size;
        this.a = new int[size];
        this.n = 0;
    }

    public boolean isEmpty() {
        return n == 0;
    }

    public boolean isFull() {
        return n == size;
    }

    public int getN() {
        return n;
    }

    public void enQueue(int x) {
        if (this.isFull())
            throw new FullQueueException("Queue is full.");
        a[n] = x;
        n++;
    }

    public int deQueue() {
        if (this.isEmpty())
            throw new EmptyQueueException("Queue is empty.");
        int minIndex = 0;
        for (int i = 0; i < n; i++)
            if (a[i] < a[minIndex])
                minIndex = i;

        int min = a[minIndex];
        for (int i = minIndex; i < n - 1; i++)
            a[i] = a[i + 1];

        n--;
        return min;
    }
}

public class S4Q2 {
    public static void main(String[] args) {
        PriorityQueue pq = new PriorityQueue(5);
        pq.enQueue(4);
        pq.enQueue(3);
        pq.enQueue(6);
        while (!pq.isEmpty())
            System.out.println(pq.deQueue());
    }
}
