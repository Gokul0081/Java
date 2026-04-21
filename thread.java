class FibonacciThread extends Thread {
    int n;

    FibonacciThread(int n) {
        this.n = n;
    }

    public void run() {
        int a = 0, b = 1;
        System.out.println("Fibonacci Series:");

        for (int i = 1; i <= n; i++) {
            System.out.print(a + " ");
            int next = a + b;
            a = b;
            b = next;
        }
        System.out.println();
    }
}

class EvenNumberThread extends Thread {
    int start, end;

    EvenNumberThread(int start, int end) {
        this.start = start;
        this.end = end;
    }

    public void run() {
        System.out.println("Even Numbers in Range:");

        for (int i = start; i <= end; i++) {
            if (i % 2 == 0) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
    }
}

public class thread {
    public static void main(String[] args) {

        FibonacciThread t1 = new FibonacciThread(10);
        EvenNumberThread t2 = new EvenNumberThread(1, 20);


        t1.start();
        t2.start();
    }
}
