package singleton;

public class HelpDeskStation {
    private String stationId;
    private CentralizedQueueSystem queueSystem;
    
    public HelpDeskStation(String stationId) {
        this.stationId = stationId;
        this.queueSystem = CentralizedQueueSystem.getInstance();
    }
    
    public void serveNext() {
        int queueNumber = queueSystem.getCurrentQueueNumber();
        System.out.println(stationId + " is now serving Queue #" + queueNumber);
    }
    
    public void resetQueue(int newNumber) {
        queueSystem.resetQueueNumber(newNumber);
        System.out.println(stationId + " reset queue to #" + newNumber);
    }
}