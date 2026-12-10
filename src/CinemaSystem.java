public class CinemaSystem {
    private TicketList ticketList;
    private SeatQueue seatQueue;
    private CancellationStack cancellationStack;

    //default constructor
    public CinemaSystem(){
        this.ticketList=null;
        this.seatQueue=null;
        this.cancellationStack=null;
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
    public void printCurrentSystem(){
        System.out.println("     Active Tickets:    ");
        ticketList.printList();
        System.out.println("     Waiting Queue:    ");
        seatQueue.printQueue();
        System.out.println("     Cancellation Records: ");
        cancellationStack.printStack();

    }

}
