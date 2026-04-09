class MyRunnable implements Runnable {
    // TODO: Override run() method
    @Override
    public void run() {
        // Loop from 1 to 5 and print numbers separated by space
        for (int i = 1; i <= 5; i++) {
            System.out.print(i + (i < 5 ? " " : ""));
        }
    }
}

public class RunnableThread {
    public static void main(String[] args) {
        // TODO: Create an instance of MyRunnable
        MyRunnable myTask = new MyRunnable();
        
        // TODO: Create a Thread object passing the runnable instance
        Thread t1 = new Thread(myTask);
        
        // TODO: Start the thread
        t1.start();
    }
}
