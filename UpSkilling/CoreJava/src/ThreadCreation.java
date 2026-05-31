class MyThread extends Thread {
    public void run() {
        for(int i = 1; i <= 5; i++) {
            System.out.println("Thread 1 running: " + i);
        }
    }
}

public class ThreadCreation {
    public static void main(String[] args) {
        MyThread t1 = new MyThread();

        Thread t2 = new Thread() {
            public void run() {
                for(int i = 1; i <= 5; i++) {
                    System.out.println("Thread 2 running: " + i);
                }
            }
        };
        t1.start();
        t2.start();
    }
}