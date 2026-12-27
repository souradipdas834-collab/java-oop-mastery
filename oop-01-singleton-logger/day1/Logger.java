package day1;

public class Logger {
    // !. Static variable holds the single shared instance
    private static Logger instance;
    private int messageCount = 0;
    // 2. Private Logger stops anyone from doing 'new Logger()'
    private Logger(){
        System.out.println("[SYSTEM] Logger initialized once");
    }
    //3. public static method returns the exact same object everytime
    public static Logger getInstance(){
        if(instance == null){
            instance = new Logger();
        }
        return instance;
    }
    public void info(String message){
        messageCount++;
        System.out.println("[ INFO "+ messageCount +"] "+ message);
    }
}
