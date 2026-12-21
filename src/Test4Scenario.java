public class Test4Scenario {
    public static void main(String[] args){
        CinemaSystem cinemaSystem=new CinemaSystem();
        cinemaSystem.addTicket(new Ticket(1,"Melis Çakır","Shutter Island", "A1", "21:00"));
        cinemaSystem.addTicket(new Ticket(2,"Esra Erez","Your Name", "A2", "14:30"));
        cinemaSystem.addTicket(new Ticket(3,"Selin Taşdemir","Howl's Moving Castle", "B1", "09:15"));
        cinemaSystem.addTicket(new Ticket(4,"Gökçesu Cirtil","Spirited Away", "B2", "18:45"));
        cinemaSystem.addTicket(new Ticket(5,"Theo James", "Your Name", "A3", "14:30"));
        cinemaSystem.addTicket(new Ticket(6, "Bellingham", "Pride & Prejudice", "C1", "22:15"));
        cinemaSystem.addTicket(new Ticket(7,"Emma Watson", "The Lord of the Rings", "C2", "12:00"));
        cinemaSystem.addTicket(new Ticket(8));
    }
}
