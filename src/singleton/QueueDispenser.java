package singleton;

public class QueueDispenser {
    private CentralizedQueueSystem queueSystem;
    
    public QueueDispenser() {
        this.queueSystem = CentralizedQueueSystem.getInstance();
    }
    
    public int issueQueueNumber() {
        int queueNumber = queueSystem.getNextQueueNumber();
        System.out.println("Queue ticket issued: #" + queueNumber);
        return queueNumber;
    }
}
