public class Test4Scenario {
    public static void main(String[] args){
        CinemaSystem cinemaSystem=new CinemaSystem();
        ConsoleView view = new ConsoleView(true);


        cinemaSystem.addTicket(new Ticket(1,"Melis Çakır","Shutter Island", "A1", "21:00"));
        cinemaSystem.addTicket(new Ticket(2,"Esra Erez","Your Name", "A2", "14:30"));
        cinemaSystem.addTicket(new Ticket(3,"Selin Taşdemir","Howl's Moving Castle", "B1", "09:15"));
        cinemaSystem.addTicket(new Ticket(4,"Gökçesu Cirtil","Spirited Away", "B2", "18:45"));
        cinemaSystem.addTicket(new Ticket(5,"Theo James", "Your Name", "A3", "14:30"));
        cinemaSystem.addTicket(new Ticket(6, "Bellingham", "Pride & Prejudice", "C1", "22:15"));
        cinemaSystem.addTicket(new Ticket(7,"Emma Watson", "The Lord of the Rings", "C2", "12:00"));
        cinemaSystem.addTicket(new Ticket(8,"customer 8","Your Name","A8","14:30"));
        cinemaSystem.addTicket(new Ticket(9,"customer 9","Pride & Prejudice","A9","09:15"));
        cinemaSystem.addTicket(new Ticket(10,"customer 10","Your Name","A10","22:45"));

        cinemaSystem.addSeatRequest(new SeatRequest(101,"Your Name",1001L));
        cinemaSystem.addSeatRequest(new SeatRequest(102,"Shutter Island",1002L));
        cinemaSystem.addSeatRequest(new SeatRequest(103,"Howl's Moving Castle",1003L));
        cinemaSystem.addSeatRequest(new SeatRequest(104,"Spirited Away",1004L));
        cinemaSystem.addSeatRequest(new SeatRequest(105,"Pride & Prejudice",1005L));

        cinemaSystem.addCancellationRecord(new CancellationRecord(1,"Melis Çakır",2001L));
        cinemaSystem.addCancellationRecord( new CancellationRecord(6,"Bellingham",2002L));

        for(int i=0; i<4;i++){
            SeatRequest served=cinemaSystem.processWaitingCustomer();
            if(served!=null){
                System.out.println("[QUEUE SERVED] "+served);
            }
        }

        //print final state
        cinemaSystem.printCurrentSystem();

        System.out.println("\n------SORTED SYSTEM STATE------");
        cinemaSystem.printTicketsBySortedShowTime();

        System.out.println();
        view.printBanner("SEAT MAP BY SESSION (CHRONOLOGICAL)");
        cinemaSystem.mappingSeatsBySession('C', 10, view);

        view.printBanner("SINGLE SESSION CHECK");
        cinemaSystem.mappingSeatsForSession("Your Name @ 14:30", 'C', 10, view);
    }
}
