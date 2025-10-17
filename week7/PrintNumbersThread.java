// Class that implements Runnable
class NumberPrinter implements Runnable {
    public void run() {
        for (int i = 1; i <= 10; i++) {
            System.out.println("Number: " + i);
            try {
                Thread.sleep(500); // pause for half a second
            } catch (InterruptedException e) {
                System.out.println("Thread interrupted");
            }
        }
    }
}

// Main class
public class PrintNumbersThread {
    public static void main(String[] args) {
        Thread t = new Thread(new NumberPrinter());
        t.start(); // Start the thread
    }
}
