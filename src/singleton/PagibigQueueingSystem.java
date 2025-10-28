package singleton;

public class PagibigQueueingSystem {
    public static void main(String[] args) {
        System.out.println("=== Pag-ibig Centralized Queuing System ===\n");
        
        // Create three help desk stations
        HelpDeskStation station1 = new HelpDeskStation("Station 1");
        HelpDeskStation station2 = new HelpDeskStation("Station 2");
        HelpDeskStation station3 = new HelpDeskStation("Station 3");
        
        // Create queue dispenser and online monitor
        QueueDispenser dispenser = new QueueDispenser();
        OnlineMonitoringSystem monitor = new OnlineMonitoringSystem();
        
        // Simulate visitors getting queue numbers
        System.out.println("--- Visitors arriving ---");
        dispenser.issueQueueNumber();
        dispenser.issueQueueNumber();
        dispenser.issueQueueNumber();
        monitor.displayCurrentQueue();
        
        System.out.println("\n--- Help desks serving customers ---");
        station1.serveNext();
        station2.serveNext();
        
        // More visitors arrive
        System.out.println("\n--- More visitors arriving ---");
        dispenser.issueQueueNumber();
        dispenser.issueQueueNumber();
        monitor.displayCurrentQueue();
        
        // Station 3 resets queue due to technical issue
        System.out.println("\n--- Technical issue: Queue reset ---");
        station3.resetQueue(100);
        monitor.displayCurrentQueue();
        
        // Continue normal operations
        System.out.println("\n--- Normal operations resume ---");
        dispenser.issueQueueNumber();
        dispenser.issueQueueNumber();
        monitor.displayCurrentQueue();
        station1.serveNext();
        
        // Verify singleton pattern - all instances share same queue
        System.out.println("\n--- Singleton Verification ---");
        CentralizedQueueSystem sys1 = CentralizedQueueSystem.getInstance();
        CentralizedQueueSystem sys2 = CentralizedQueueSystem.getInstance();
        System.out.println("Same instance? " + (sys1 == sys2));
        System.out.println("Current Queue: " + sys1.getCurrentQueueNumber());
    }
}