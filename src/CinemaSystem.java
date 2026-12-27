public class CinemaSystem {
    //instance variables
    private TicketList ticketList;
    private SeatQueue seatQueue;
    private CancellationStack cancellationStack;

    private final ConsoleView consoleView;

    //default constructor
    public CinemaSystem(){
        this.ticketList=new TicketList();
        this.seatQueue=new SeatQueue();
        this.cancellationStack=new CancellationStack();
        //renkli ANSI çıktı istersek true yapalım
        this.consoleView=new ConsoleView(true);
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
    // and remove from active tickets
    public void addCancellationRecord(CancellationRecord cancellationRecord){
        cancellationStack.push(cancellationRecord);
        ticketList.removeTicket(cancellationRecord.getTicketId());
    }

    //dequeue a waiting customer from the queue
    public SeatRequest processWaitingCustomer(){
        return seatQueue.dequeue();
    }

    //confirm a customer from waiting list if it is available
    public Ticket confirmNewTicket(int ticketId,String showTime,char maxRow,int maxColumn){
        SeatRequest seatRequest=seatQueue.dequeue();
        if(seatRequest==null){
            return null;
        }
        //check if there is an available seat
        String available= ticketList.findFirstAvailableSeat(seatRequest.getMovieName(),showTime,maxRow,maxColumn);
        if(available==null){
            return null;
        }
        //create new ticket
        Ticket ticket=new Ticket(ticketId, seatRequest.getCustomerName(), seatRequest.getMovieName(),available,showTime);
        //add it to the active ticket list
        ticketList.addTicket(ticket);
        return ticket;
    }


    //print current ticket system
    public void printCurrentSystem(){

        //active tickets
        System.out.println(consoleView.colorize("ACTIVE TICKETS ("+ticketList.size()+")",ConsoleView.BRIGHT_PINK));
        ConsoleView.printLanternFlowerDivider(consoleView,4);
        ticketList.printList();

        //waiting queue
        System.out.println();
        System.out.println(consoleView.colorize("WAITING QUEUE",ConsoleView.CYAN));
        ConsoleView.printLanternFlowerDivider(consoleView,4);
        seatQueue.printQueue();

        //cancellation records
        System.out.println();
        System.out.println(consoleView.colorize("CANCELLATION RECORDS",ConsoleView.PINK));
        ConsoleView.printLanternFlowerDivider(consoleView,4);
        cancellationStack.printStack();

        //sorted tickets
        System.out.println();
        System.out.println(consoleView.colorize("ACTIVE TICKETS (Sorted by Show Time)",ConsoleView.BRIGHT_YELLOW));
        ConsoleView.printLanternFlowerBand(consoleView);
        ticketList.printTicketsSortedByShowTime();
    }

    public void printTicketsBySortedShowTime(){
        ticketList.printTicketsSortedByShowTime();
    }

    //creativity overload:pass a custom ConsoleView if needed
    public void mappingSeatsBySession(char maxRow, int maxColumn, ConsoleView view){
        ticketList.mappingSeatsBySession(maxRow,maxColumn,view);
    }

    //creativity overload: single movie seat map with a custom ConsoleView
    public void mappingSeatsForSession(String sessionKey, char maxRow, int maxColumn, ConsoleView view){
        ticketList.mappingSeatsForSession(sessionKey,maxRow,maxColumn,view);
    }
}
