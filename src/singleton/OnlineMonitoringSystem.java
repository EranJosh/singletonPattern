package singleton;

public class OnlineMonitoringSystem {
    private CentralizedQueueSystem queueSystem;
    
    public OnlineMonitoringSystem() {
        this.queueSystem = CentralizedQueueSystem.getInstance();
    }
    
    public void displayCurrentQueue() {
        int currentQueue = queueSystem.getCurrentQueueNumber();
        System.out.println("Online Monitor: Current Queue Number = " + currentQueue);
    }
}