package singleton;

public class CentralizedQueueSystem {
    private static CentralizedQueueSystem instance;
    private int currentQueueNumber;
    
    // Private constructor prevents external instantiation
    private CentralizedQueueSystem() {
        this.currentQueueNumber = 0;
    }
    
    // Thread-safe singleton instance getter
    public static synchronized CentralizedQueueSystem getInstance() {
        if (instance == null) {
            instance = new CentralizedQueueSystem();
        }
        return instance;
    }
    
    // Get next queue number for a visitor
    public synchronized int getNextQueueNumber() {
        return ++currentQueueNumber;
    }
    
    // Get current queue number (for monitoring)
    public synchronized int getCurrentQueueNumber() {
        return currentQueueNumber;
    }
    
    // Reset queue number (for help desk stations)
    public synchronized void resetQueueNumber(int newNumber) {
        this.currentQueueNumber = newNumber;
    }
}

