public class Test2Scenario {
    public static void main(String[] args) {
        ConsoleView view=new ConsoleView(true);
        //create a new queue
        SeatQueue seatQueue = new SeatQueue();
        //create new requests
        SeatRequest request1 = new SeatRequest(1120, "Shutter Island", 2030L,"Melis Çakır");
        SeatRequest request2 = new SeatRequest(1121, "Your Name",1100L,"Esra Erez");
        SeatRequest request3 = new SeatRequest(1122,  "Howl's Moving Castle",1800L,"Selin Taşdemir");
        SeatRequest request4 = new SeatRequest(1123, "Pride & Prejudice", 2330L,"Büşra Oğuz");
        SeatRequest request5 = new SeatRequest(1124,"Spirited Away", 1400L, "Gökçesu Cirtil");
        SeatRequest request6 = new SeatRequest(1125, "Shrek", 1000L,"Kaan Oğuz");
        SeatRequest request7 = new SeatRequest(1126, "The Lord of the Rings", 1930L,"Nefin Coşkun");
        SeatRequest request8 = new SeatRequest(1127,  "Your Name",1730L,"Theo James");

        //add 8 requests in queue
        seatQueue.enqueue(request1);
        seatQueue.enqueue(request2);
        seatQueue.enqueue(request3);
        seatQueue.enqueue(request4);
        seatQueue.enqueue(request5);
        seatQueue.enqueue(request6);
        seatQueue.enqueue(request7);
        seatQueue.enqueue(request8);

        //banner with theme
        view.printBanner();

        //display the initial queue
        System.out.println(view.colorize("TASK 2 - Seat Waiting Queue ("+seatQueue.size()+" requests) ",ConsoleView.BRIGHT_PINK));
        seatQueue.printQueue();
        ConsoleView.printLanternFlowerDivider(view,4);

        //remove 3 requests in queue
        System.out.println();
        System.out.println(view.colorize("Processing requests...",ConsoleView.BRIGHT_PINK));
        seatQueue.dequeue();
        seatQueue.dequeue();
        seatQueue.dequeue();

        //display the remaining queue
        System.out.println();
        System.out.println(view.colorize("Final Queue ("+seatQueue.size()+" requests) ",ConsoleView.BRIGHT_PINK));
        seatQueue.printQueue();
        ConsoleView.printLanternFlowerDivider(view,4);
    }
}

