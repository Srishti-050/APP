// Thread to print multiplication table of 5
class Table5 extends Thread {
    public void run() {
        for (int i = 1; i <= 10; i++) {
            System.out.println("5 x " + i + " = " + (5 * i));
            try {
                Thread.sleep(400); // pause for readability
            } catch (InterruptedException e) {
                System.out.println("Table 5 thread interrupted");
            }
        }
    }
}

// Thread to print multiplication table of 10
class Table10 extends Thread {
    public void run() {
        for (int i = 1; i <= 10; i++) {
            System.out.println("10 x " + i + " = " + (10 * i));
            try {
                Thread.sleep(400); // pause for readability
            } catch (InterruptedException e) {
                System.out.println("Table 10 thread interrupted");
            }
        }
    }
}

// Main class
public class MultiplicationTables {
    public static void main(String[] args) {
        Table5 t1 = new Table5();
        Table10 t2 = new Table10();

        t1.start();
        t2.start();
    }
}
