public class CinemaSystem {
    private TicketList ticketList;
    private SeatQueue seatQueue;
    private CancellationStack cancellationStack;

    //default constructor
    public CinemaSystem(){
        this.ticketList=new TicketList();
        this.seatQueue=new SeatQueue();
        this.cancellationStack=new CancellationStack();
    }

    //Add a new ticket to the system
    public void addTicket(Ticket ticket){
        ticketList.addTicket(ticket);
    }

    //Add a seat request to the queue
    public void addSeatRequest(SeatRequest seatRequest){
        seatQueue.enqueue(seatRequest);
    }

    //Add a cancellation record to the stack
    public void addCancellationRecord(CancellationRecord cancellationRecord){
        cancellationStack.push(cancellationRecord);
    }

    //dequeue a waiting customer from the queue
    public SeatRequest processWaitingCustomer(){
        return seatQueue.dequeue();
    }

    //print current ticket system
    public void printCurrentSystem(){
        System.out.println("\nActive Tickets:    ");
        ticketList.printList();
        System.out.println("\nWaiting Queue:    ");
        seatQueue.printQueue();
        System.out.println("\nCancellation Records: ");
        cancellationStack.printStack();
        System.out.println("\nActive Tickets Sorted by Show Time: ");
        ticketList.printTicketsSortedByShowTime();
    }

    public void printTicketsBySortedShowTime(){
        ticketList.printTicketsSortedByShowTime();
    }
}
