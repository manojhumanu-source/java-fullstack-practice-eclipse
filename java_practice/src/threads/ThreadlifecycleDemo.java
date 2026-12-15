package threads;

public class ThreadlifecycleDemo {
    public static void main(String[] args) throws InterruptedException {
        Thread thread = new Thread(() -> {
            try {
              
                Thread.sleep(500); 
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });

        // 1. NEW: Thread object instantiated, but not started
        System.out.println("State 1: " + thread.getState()); 

        // 2. RUNNABLE: Thread starts execution
        thread.start();
        System.out.println("State 2: " + thread.getState()); 

        // Give the thread a moment to enter sleep()
        Thread.sleep(100); 

        // 3. TIMED_WAITING: Thread is currently sleeping
        System.out.println("State 3: " + thread.getState()); 

        // Wait for the thread to completely finish
        thread.join(); 

        // 4. TERMINATED: Thread has finished run() execution
        System.out.println("State 4: " + thread.getState()); 
    }
}
