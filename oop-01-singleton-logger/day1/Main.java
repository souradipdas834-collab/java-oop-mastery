package day1;

public class Main {
    static void main() {
        // Testing private : Uncomment below line to see compile error
        // Logger logger1 = new Logger();
        Logger logger1 = Logger.getInstance();
        Logger logger2 = Logger.getInstance();

        logger1.info("Starting Mock Engine...");
        logger2.info("Loaded /api/users route...");

        // prints 'true' because both variable point to the exact same object
        System.out.println("Same logger instance? "+(logger1 == logger2));
    }
}
