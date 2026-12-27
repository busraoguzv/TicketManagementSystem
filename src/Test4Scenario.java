public class Test4Scenario {
    public static void main(String[] args){
        CinemaSystem cinemaSystem=new CinemaSystem();
        ConsoleView view = new ConsoleView(true);

        //tek seferlik animasyon
        view.playLanternIntro();


        cinemaSystem.addTicket(new Ticket(1,"Melis Çakır","Tangled", "A1", "14:30"));
        cinemaSystem.addTicket(new Ticket(2,"Esra Erez","Pride & Prejudice", "A2", "09:15"));
        cinemaSystem.addTicket(new Ticket(3,"Selin Taşdemir","Pride & Prejudice", "B1", "09:15"));
        cinemaSystem.addTicket(new Ticket(4,"Gökçesu Cirtil","Spirited Away", "B2", "21:00"));
        cinemaSystem.addTicket(new Ticket(5,"Theo James", "Tangled", "A3", "14:30"));
        cinemaSystem.addTicket(new Ticket(6,"Bellingham", "Pride & Prejudice", "C1", "22:15"));
        cinemaSystem.addTicket(new Ticket(7,"Emma Watson", "The Lord of the Rings", "C2", "21:00"));
        cinemaSystem.addTicket(new Ticket(8,"Evelyn Brooks","The Lord of the Rings","A8","14:30"));
        cinemaSystem.addTicket(new Ticket(9,"Chloe Foster","Pride & Prejudice","A9","09:15"));
        cinemaSystem.addTicket(new Ticket(10,"Leo Vance","Spirited Away","A10","21:00"));

        cinemaSystem.addSeatRequest(new SeatRequest(101,"The Lord of the Rings",1001L,"Damon Salvatore"));
        cinemaSystem.addSeatRequest(new SeatRequest(102,"Tangled",1002L,"Caroline Forbes"));
        cinemaSystem.addSeatRequest(new SeatRequest(103,"Tangled",1003L,"Klaus Mikaelson"));
        cinemaSystem.addSeatRequest(new SeatRequest(104,"Spirited Away",1004L,"Rebekah Mikael"));
        cinemaSystem.addSeatRequest(new SeatRequest(105,"Pride & Prejudice",1005L,"Stefan Salvatore"));

        // 10 active tickets for initial state
        cinemaSystem.printCurrentSystem();

        System.out.println();
        //cancel 2 tickets
        cinemaSystem.addCancellationRecord(new CancellationRecord(1,"Melis Çakır",2001L));
        cinemaSystem.addCancellationRecord( new CancellationRecord(6,"Bellingham",2002L));

        //show times for new tickets
        String[] showTimes={"14:30","21:00","09:15","09:15"};
        //process 4 seat requests
        for(int i=0; i<4;i++){
            int ticketId=i+11;
            //if the hall is available create new ticket and add it active tickets
            Ticket confirmed=cinemaSystem.confirmNewTicket(ticketId,showTimes[i],'C',10);
            if(confirmed!=null){
                System.out.printf("✔️ Served → %-3d | %-16s | %-23s | %-4s | %-5s%n",confirmed.getTicketId(),confirmed.getCustomerName(),confirmed.getMovieName(), confirmed.getSeatNumber(), confirmed.getShowTime());
            }
        }
        System.out.println();

        //print final state
        cinemaSystem.printCurrentSystem();

        System.out.println();
        System.out.println(view.colorize("SEAT MAP BY SESSION (CHRONOLOGICAL)",ConsoleView.BRIGHT_PINK));
        //all movie sessions shows up
        view.printBanner();
        cinemaSystem.mappingSeatsBySession('C', 10, view);

        System.out.println();
        System.out.println(view.colorize("SINGLE SESSION CHECK",ConsoleView.CYAN));
        ConsoleView.printLanternFlowerBand(view);
        //we can check single session
        cinemaSystem.mappingSeatsForSession("Tangled @ 14:30", 'C', 10, view);
    }
}
