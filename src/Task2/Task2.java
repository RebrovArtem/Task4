package Task2;
import java.util.concurrent.*;

public class Task2 {
    private static final Object lock = new Object();
    private static boolean locked = false;

    static class Thread1 implements Runnable {
        @Override
        public void run() {
            while (true) {
                synchronized (lock) {
                    while (locked) {
                        try {
                            lock.wait();
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                            return;
                        }
                    }
                    System.out.println("1");
                    locked = true;
                    lock.notify();
                }
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        }
    }

    static class Thread2 implements Runnable {
        @Override
        public void run() {
            while (true) {
                synchronized (lock) {
                    while (!locked) {
                        try {
                            lock.wait();
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                            return;
                        }
                    }
                    System.out.println("2");
                    locked = false;
                    lock.notify();
                }
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        }
    }

    public static void main(String[] args) {
        ExecutorService es = Executors.newFixedThreadPool(2);
        es.submit(new Thread1());
        es.submit(new Thread2());
        es.shutdown();
    }
}