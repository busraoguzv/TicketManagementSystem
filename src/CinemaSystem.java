public class CinemaSystem {
    private TicketList ticketList;
    private SeatQueue seatQueue;
    private CancellationStack cancellationStack;
    //konsolda temiz çıktı için default renksiz
    private final ConsoleView consoleView;

    //default constructor
    public CinemaSystem(){
        this.ticketList=new TicketList();
        this.seatQueue=new SeatQueue();
        this.cancellationStack=new CancellationStack();
        //renkli ANSI çıktı istersek true yapalım
        this.consoleView=new ConsoleView(false);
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
        //
        consoleView.printBanner("  -    ");

        consoleView.printSectionHeader("ACTIVE TICKETS ("+ticketList.size()+")");
        ticketList.printList();

        consoleView.printSectionHeader("WAITING QUEUE");
        seatQueue.printQueue();

        consoleView.printSectionHeader("CANCELLATION RECORDS");
        cancellationStack.printStack();

        consoleView.printSectionHeader("ACTIVE TICKETS (Sorted by Show Time)");
        ticketList.printTicketsSortedByShowTime();
    }

    public void printTicketsBySortedShowTime(){
        ticketList.printTicketsSortedByShowTime();
    }

    //creativity:all movie seat maps using the shared ConsoleView
    public void mappingSeatsBySession(char maxRow, int maxColumn){
        ticketList.mappingSeatsBySession(maxRow,maxColumn,consoleView);
    }

    //creativity overload:pass a custom ConsoleView if needed
    public void mappingSeatsBySession(char maxRow, int maxColumn, ConsoleView view){
        ticketList.mappingSeatsBySession(maxRow,maxColumn,view);
    }

    //creativity:single movie seat map using the shared ConsoleView
    public void mappingSeatsForSession(String sessionKey, char maxRow, int maxColumn){
        ticketList.mappingSeatsForSession(sessionKey,maxRow,maxColumn,consoleView);
    }

    //creativity overload: single movie seat map with a custom ConsoleView
    public void mappingSeatsForSession(String sessionKey, char maxRow, int maxColumn, ConsoleView view){
        ticketList.mappingSeatsForSession(sessionKey,maxRow,maxColumn,view);
    }
}
